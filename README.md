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

When actor is infected, each turn they will have chance to zombify(turn into zombie).
Infection has duration thus won't last forever(actor might not turn if they're lucky). 
Note that the zombify chance and duration can be different based on zombie types.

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
High-level class: Zombie abstract class(extends after NPA)
Low-level class: classes of zombies (ZombieTank & ZombieInfector), zombie weapon(ZombieBite), Infection status
Interface: Infectious(for ZombieBite)

## REQ4: Day/Night Cycle - Survival After Dark!

The frozen wasteland is no longer static! Time flows and brings terror with the darkness. When night falls, zombies become unstoppable hunters, animals flee in panic, and the Explorer must fight to survive until dawn!

Now, there will be a day and night cycle in the game, where the world alternates between Day and Night phases every 10 turns.

During Daytime, zombies are sluggish and have a 50% chance to skip their turn. Animals behave normally, and the Explorer's warmth decreases by 1 per turn as usual.

During Nighttime, zombies become enhanced predators that move twice per turn and never skip. Animals become frightened and flee from all actors. The Explorer's warmth decreases by 2 per turn because of the harsh cold.

Campfires can be lit during the day using LightCampfireAction. At night, campfires provide +2 warmth per turn to adjacent actors. Campfires last for 5 turns and leave behind Ash when they burn out.

Shadow Pools spawn randomly at night (10% chance per empty ground). Zombies standing on Shadow Pools regenerate 5 HP per turn. Shadow Pools disappear completely when day returns.

The Sleep Mechanic (using existing SleepAction, modified for nighttime-only) allows the Explorer to rest at a Bedroll or adjacent to Campfire during nighttime only. Sleeping takes 3 turns and restores 50 HP, 10 Hydration, and 10 Warmth. However, if attacked during sleep, the Explorer wakes immediately and loses 50 HP from surprise attack.

All actors implement TimeAware interface to respond to day or night transitions. Zombies implement Nocturnal interface to gain night bonuses, while animals implement Diurnal interface to flee at night (they don't function well at night),

The following provides a summary of each concrete class mentioned in this requirement:

TimeManager: Singleton that tracks current turn and phase. Changes phase every 10 turns.lets all TimeAware actors when time changes. 

Campfire: Ground type that can be lit during daytime. At night provides +2 warmth per turn to adjacent actors. Lasts 5 turns then becomes Ash. Implements TimeAware. 

ShadowPool: Ground type that spawns randomly at night (10% chance per ground). Zombies on Shadow Pools regenerate 5 HP per turn. Disappears at dawn. Implements TimeAware. 

Ash: Ground type left behind after Campfire burns out. No special properties. 

NocturnalBehaviour: Behaviour that makes zombies more aggressive at night by enabling double movement. Applied to Nocturnal creatures when night begins.

FleeNightBehaviour: Behaviour that makes animals flee from nearby actors during nighttime. Applied to Diurnal creatures at night.

SleepBehaviour: Multi-turn behaviour that handles 3-turn sleep sequence. Restores 50 HP, 10 Hydration, 10 Warmth after completion. If interrupted, applies 50 HP penalty.

LightCampfireAction: Action that places Campfire at Explorer's location. Only available during daytime.

New classes: High-level class: TimeManager (singleton) Interfaces: Nocturnal, Diurnal, TimeAware Low-level classes: Campfire, ShadowPool, Ash (ground types); NocturnalBehaviour, FleeNightBehaviour, SleepBehaviour (behaviours); LightCampfireAction (action)

## Contribution Log:
https://docs.google.com/spreadsheets/d/16ePII8UrmL9jQURRNBG12nkbc75r4hQvJ4nVbP08CKc/edit?gid=1582995291#gid=1582995291

