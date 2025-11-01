# FIT2099 Assignment (Semester 2, 2025)
```                                                                             
`7MMF'     A     `7MF'`7MMF'`7MN.   `7MF'MMP""MM""YMM `7MM"""YMM  `7MM"""Mq.  
  `MA     ,MA     ,V    MM    MMN.    M  P'   MM   `7   MM    `7    MM   `MM. 
   VM:   ,VVM:   ,V     MM    M YMb   M       MM        MM   d      MM   ,M9  
    MM.  M' MM.  M'     MM    M  `MN. M       MM        MMmmMM      MMmmdM9   
    `MM A'  `MM A'      MM    M   `MM.M       MM        MM   Y  ,   MM  YM.   
     :MM;    :MM;       MM    M     YMM       MM        MM     ,M   MM   `Mb. 
      VF      VF      .JMML..JML.    YM     .JMML.    .JMMmmmmMMM .JMML. .JMM.
```
# Assignment 2:

Description for REQ5:
We have two stateful creatures implemented for this requirement: Phoenix and Dragon.

The Phoenix has three states that can be changed which are DestroyState,VerdantState and DrainingState. Each state can 
be changed in predetermined ways, and the probability is 25% each for another two different states and 50% 
to remain this state.

The effect for each State:

DestroyState: Destroy the current ground which Phoenix is at to Dirt.

VerdantState: Plants the current ground which Phoenix is at to HealingTree. If any actor walks to it, 
it will receive healing of 10 health for 3 turns(can be stacked)

DrainingState: Phoenix has a new AbsorbHealthBehaviour that can absorb the health(50 health) 
from one of the nearest actors and regulate this health on its health point.

The Dragon has three states that can be changed which are FireState,IceState and GrowState. 
Each state can be changed in predetermined ways：

The probability for each State:

FireState: 25% each to other states, 50% remained this state

IceState: 50% to GrowState, 50% remained this state

GrowState: 50% each to other states

The effect for each State:

FireState: Ignite surroundings around it if no enemies are nearby(new IgniteSurroundingBehaviour), 
apply burning effect to the target when attacking(3 damage per turn, last 5 turns)

IceState: Apply frostbite effect to the target when attacking(minus 1 warmth per turn, last 5 turns)

GrowState: Restore health to max and increase max health by 5.

# Assignment 3
## REQ 3: Zombies In Winter!

Oh, no! Zombies have taken over the World of our game, will our explorer survive such apocalypse in the harsh winter?

Now, there will be zombies in the game, where zombie can be in different types(currently Tank and Infector).

Some type of zombie attack from their intrinsic weapon are infectious(implements Infectious), 
that can infect other actor. Do note that not all zombie types have infectious weapons.

Currently in this requirement, we only have ZombieBIte as their intrinsic weapon
(but future zombie type may have other weapon instead).

When zombies that have infectious weapon attacks successfully, 
they will infect other actor with their virus(as an infection status).
Do note that infection status cannot be stacked, thus only one is possible on each actor.

When actor is infected, each turn they will have chance to zombify(turn into zombie).
Infection has duration thus won't last forever(actor might not turn if they're lucky). 
Note that the zombify chance and duration can be different based on zombie types.

Edit: this part is now a new class(Zombification) to split responsibility, where it implements
Zombifier to follow DIP(see more in rationale).

Once zombified, the type of zombie they turn into depends on their max HP, where:
1) Infected turns into a ZombieTank if their max HP is >= 200.
2) Infected turns into a Zombie Infector if their max HP is < 200.

Here is a brief description of each concrete class I mentioned throughout this requirement where I believe I have not fully explained yet:

Zombie Bite: has base damage of 10 with 80% hit rate, can infect other actor when attacking
(Zombify Chance and duration are given by the zombie type)

Zombie Tank: has 300 hp, use zombie bite to attack 
that infects other actor with 50% zombify chance that last 3 turns. 
Its display character is 'Z'

Zombie Infector: has 100 hp, use zombie bite to attack 
that infects other actor with 80% zombify chance that last 8 turns. 
Its display character is 'z'

New classes:
High-level class: Zombie abstract class(extends after NPA), Zombification
Low-level class: classes of zombies (ZombieTank & ZombieInfector), zombie weapon(ZombieBite), 
Infection status, Zombification, ZombificationFactory
Interface: Infectious(for ZombieBite), Zombifier(for Zombification)

### Unit Testing:

Here are the Test list for the implementation of this requirement:

#### ZombificationFactoryTest

Purpose: Verify that the zombification factory returns the correct zombie subclass depending on an actor’s maximum HP.

Tests

##### createZombie_withHpExactlyAtThreshold_returnsZombieTank

Setup: mocked Actor with getMaximumAttribute(BaseAttributes.HEALTH) == 200

Assertion: factory returns an instance of ZombieTank (exact class equality).

##### createZombie_withHpBelowThreshold_returnsZombieInfector

Setup: mocked Actor with HP 199

Assertion: factory returns ZombieInfector.

#### ZombieBiteTest

Purpose: Verify the ZombieBite intrinsic weapon infection logic across three scenarios.

Tests

##### attack_hits_and_targetNotInfected_addsInfectionStatus_and_returnsInfectionMessage

Setup: ZombieBite forced to hit; subclass override simulates isTargetInfected(...) == false and returns a mocked Infection from createInfectionStatus(...).

Assertion: target.addStatus(...) is called once with an Infection and result string contains “is now infected”.

##### attack_misses_doesNotAddInfectionStatus

Setup: ZombieBite forced to miss.

Assertion: result string contains “misses”, target.addStatus(...) is never called.

##### attack_hits_but_targetAlreadyInfected_doesNotAddAnotherStatus

Setup: ZombieBite forced to hit; isTargetInfected(...) == true.

Assertion: no addStatus(...) calls and result string does not mention infection.

Note: tests achieve deterministic hit/miss by using a small TestZombieBite subclass that sets hitRate and overrides small protected wrapper methods to control injection points without static mocking.

#### ZombificationLocationTest

Purpose: Verify that Zombification.zombify(Location, Actor) adds the correct concrete zombie type to a Location as a side-effect.

Test

##### zombify_withHpAtThreshold_addsZombieTankToLocation

Setup: mocked GameMap with a small in-test map that records addActor(...) calls; Actor mock returns HP 200 and a string from unconscious(...).

Assertion: Location.containsAnActor() is true; location.getActor() returns an instance whose class is ZombieTank; returned message mentions a Zombie Tank.


## REQ4: Day/Night Cycle - Survival After Dark!

The frozen wasteland is no longer static! Time flows in the game world. The world alternates between Day and Night phases every 10 turns, affecting gameplay conditions.

Now, there will be a day and night cycle in the game, where the world alternates between Day and Night phases every 10 turns.

During Daytime, the game displays a sun symbol (☀) and conditions are normal.

During Nighttime, the game displays a moon symbol (☾) and the Explorer's warmth decreases by 2 per turn instead of 1 due to the harsh cold.

Campfires can be lit during the day using LightCampfireAction. At night, campfires provide +2 warmth per turn to adjacent actors. Campfires last for 5 turns and leave behind Ash when they burn out.

The Sleep Mechanic allows the Explorer to rest at a Bedroll during nighttime only. Sleeping takes 3 turns and restores 50 HP, 10 Hydration, and 10 Warmth as usual.

The following provides a summary of each concrete class mentioned in this requirement:

TimeManager: Singleton that tracks current turn and phase. Changes phase every 10 turns. Display shows ☀ for day, ☾ for night.

Campfire: Ground type that can be lit during daytime. At night provides +2 warmth per turn to adjacent actors. Lasts 5 turns then becomes Ash. Its character is '✦'

Ash: Ground type left behind after Campfire burns out. No special properties. Its display character is '░'

DayNightDisplay: Helper class that shows the current time phase symbol in the game display.

LightCampfireAction: Action that places Campfire at Explorer's location. Only available during daytime.

New classes: High-level class: TimeManager, DayNightDisplay Low-level classes: Campfire, Ash (ground types); LightCampfireAction (action)

## Contribution Log:
https://docs.google.com/spreadsheets/d/16ePII8UrmL9jQURRNBG12nkbc75r4hQvJ4nVbP08CKc/edit?gid=1582995291#gid=1582995291

