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

## REQ1: WildAppleSproutTest
This unit test verifies the growth stages of Wild Apple Sprouts in two different maps which are forest and plains, as well as fruit production behavior of Wild Apple Sprouts as described in REQ1: Flora II – Attack of the Plants.
This can make sure
Growth follows the correct timeline in each kind of map.
Plants skip or include specific growth stages based on the environment.
Apple production frequency matches the specification.

Test Method
testWildAppleSproutSkipSaplingInPlains()
Description
Ensures Wild Apple Sprouts in the Plains skip the sapling stage and directly grow into a tree ('T') after 3 turns.
Input Cases
Turn counts: 0–3 (boundary & normal)

Test Method
testWildAppleGrowToTreeInForest()
Description
Verifies that Wild Apple Sprouts in the Forest grow into Saplings ('t') after 3 turns, following normal progression.
Input Cases
Turn counts: 0–3 (edge at 3)

Test Method
testWildAppleSproutProduceAppleInPlains()
Description
Confirms that in the Plains, Wild Apple Sprouts produce apples every turn, accumulating correctly across consecutive turns.
Input Cases
Turns: 1 and 2 (production count check)

## REQ 2: REQ2: Animal Spawning II – Revenge of the Spawners
The wilderness has evolved — new animals and environmental interactions reshape the survival landscape!
This requirement expands the existing spawning system by introducing Crocodiles (<), the Swamp (~) ground type,
and new contextual spawn effects for all major animals.

It also enhances the YewBerryTree to become reactive, dropping berries when an actor approaches

# OVERVIEW
Adds a new Crocodile (<) species with poison and warmth mechanics.

Introduces Swamp (~) terrain that only spawns animals when a nearby actor is detected.

Extends existing animals (Deer, Bear, Wolf) with unique post-spawn effects using the new Spawning interface.

Enhances YewBerryTree to dynamically drop fruit when an actor is near.

# Behaviour summary
Crocodile

HP: 300  Warmth: starts at 55

Intrinsic Weapon: Bite — 80 damage, 75% hit rate

Special Effect: Poisons all adjacent actors for 3 turns (10 damage per turn) when spawned

Spawn Locations: Meadows (Forest) and Tundra (Plains)

Removed from the map once warmth reaches 0

Swamp (~)

New spawnable ground that activates only if an actor is nearby

50% chance to spawn either a Deer or a Crocodile

All spawned animals start poisoned for 10 turns (5 damage per turn)

Deer
Post-Spawn Effect: Spawns an Apple in one random adjacent tile

Bear
Post-Spawn Effect: Spawns YewBerries with a 50% chance in each adjacent exit

Wolf
Post-Spawn Effect: Grows a YewBerryTree in one random exit
Trees grown by wolves are special — they drop berries immediately when an actor is near

New Classes and Interfaces
Swamp -New ground type implementing Spawnable; detects nearby actors before spawning animals.
Crocodile -New animal subclass with poison and warmth systems; implements Spawning.
Spawning -Interface defining post-spawn environmental effects for animals.

# Test coverage summary
-> Crocodile test
-testCrocodile_BaseAttributes() (Typical)
-Verifies Crocodile starts with correct base stats — display char <, warmth = 55, HP = 300.
-testCrocodile_RemovedWhenWarmthZero() (Edge)
-Tests the removal logic when warmth reaches 0 (boundary condition for unconsciousness).
- testCrocodile_PoisonEffectDeals10DamagePerTurnFor3Turns() (Edge)
   - Tests poison duration (3 turns) and cumulative damage accuracy.
- testCrocodile_SpawnEffect_NoActorsNearby_NoPoisonApplied() (INvalid)
   -  No nearby actors — should not throw or apply status.
      -> Swamp Spawning Tests
- testSwamp_SpawnsOnlyWhenActorNearby() (Typical) - Ensures swamps only spawn animals when at least one actor is nearby.
- testSwamp_NoActorNearby_NoSpawnOccurs() (invalid)
   - Confirms swamp does not spawn animals when trigger condition (nearby actor) is absent.

-> Deer Spawning Tests
- testDeer_SpawnsExactlyOneAppleInOneExit() (Typical)
   - Validates that exactly one Apple (‘a’) spawns when a Deer appears.

-> Bear Spawning Tests
- testBear_SpawnsYewBerriesAround() (Typical)
   - Checks 50% probability of spawning YewBerries (‘x’) around exits after a Bear spawn.

-> Wolf Spawning & YewBerryTree Behaviour
- testWolf_GrowsExactlyOneYewBerryTreeInOneExit() (Typical)
   - Verifies exactly one mature YewBerryTree (‘Y’) grows after Wolf spawn.
- testWolf_GrownYewBerryTreeDropsBerryWhenActorNearby() (Edge)
   - Simulates an approaching actor to confirm the tree drops YewBerries (‘x’) contextually (dynamic proximity trigger).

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

**Unit Testing – REQ4: Day/Night Cycle**

Here are the unit tests created to verify the implementation and behavior of the day/night cycle system, including time tracking, campfire interaction, and the sleep mechanic.

1)**TimeManagerTest**

Purpose:
To ensure the TimeManager correctly tracks turns, alternates between day and night every 10 turns, and resets properly for test reproducibility.
Tests:
advanceTurn_incrementsTurnCountCorrectly
Setup: Call advanceTurn() multiple times on a fresh instance.
Assertion: getTurnCount() increases by one each call.
testDayNightCycleSwitch:
Setup: Simulate 20 turns and observe phase changes.
Assertion: isNight() is false for the first 10 turns (☀ Day) and true for the next 10 turns (☾ Night).
testResetFunctionality:
Setup: Advance several turns, then call reset().
Assertion: Turn count resets to 0 and phase returns to daytime.

2)**CampfireTest**

Purpose:
To verify that the Campfire behaves correctly throughout its lifecycle — providing warmth at night, lasting exactly 5 turns, and transforming into Ash when it burns out.
Tests:
testCampfireBurnsOutAfterFiveTurns:
Setup: Place a Campfire on a mock location and simulate five ticks.
Assertion: After five turns, the ground becomes an Ash instance.
testCampfireProvidesWarmthAtNight:
Setup: Mock an Actor next to a campfire and set time to nighttime.
Assertion: actor.modifyAttribute(WARMTH, INCREASE, 2) is called once per tick.
testCampfireCannotBeEnteredByActor:
Setup: Create a new campfire and a mock actor.
Assertion: canActorEnter(actor) returns false.

3)**SleepActionTest**

Purpose:
To validate that sleeping is only allowed at night and that it correctly restores health, hydration, and warmth once completed.
Tests:
testSleepNotAllowedDuringDay:
Setup: Mock TimeManager to return false for isNight().
Assertion: The result message indicates that the actor cannot sleep during daytime.
testSleepRestoresStatsAtNight:
Setup: Mock a Sleepable object and actor; simulate night phase.
Assertion: After the final sleep turn, actor.heal(50) and actor.modifyAttribute(HYDRATION/WARMTH, INCREASE, 10) are called once each.
testMenuDescriptionShowsRemainingSleepTurns:
Setup: Mock Sleepable with getSleepTime() returning 3.
Assertion: menuDescription(actor) displays “Sleep 3 turns”.

These tests confirm that time transitions correctly between ☀ Day and ☾ Night every 10 turns, the Campfire lasts 5 turns and provides warmth only at night before turning into Ash, and the SleepAction restores attributes exclusively during nighttime.
Each test includes typical, boundary, and invalid cases, ensuring REQ4’s day/night mechanics function reliably and integrate consistently within the game engine.

## Req 5: The Mystery Scholar

In the quiet corners of the world, a mysterious figure known only as The Scholar appears without warning.
Cloaked in flowing robes and carrying ancient scrolls, he roams the lands of Forest, Plains, and beyond,
seeking curious adventurers who crave wisdom more than wealth.

When the player encounters The Scholar and chooses to speak with him, he poses a trivia question — not from
the world of the game, but from the real world, fetched live through the Open Trivia Database (Open Trivia DB API).

Each question is random, unpredictable, and drawn from a vast collection of global knowledge.
The player must think carefully before answering — for The Scholar rewards intelligence but punishes ignorance.

**Gameplay Flow**
1. **Encounter**
    - The *Mystery Scholar* spawns on the game maps.
    - When the player interacts, the game fetches a live trivia question using the Open Trivia DB API.
    - The question includes multiple-choice answers shown in the console.

2. **Challenge**
    - The player selects an answer.
    - The system compares it with the correct answer returned by the API.

3. **Outcome** (handled by `TriviaRewardSystem`)
    - **Correct Answer:**  
      The Scholar smiles and offers a choice:
        - Recover 10 Health Points

    - **Incorrect Answer:**  
      The Scholar frowns and lets the player choose their punishment:
        - Lose 5 Health Points

The following provides a summary of each new classes introduced in this requirement:

**Interface - ExternalAPIService<T>:**
An abstraction for any external API integration in the game.
It handle communication with an external API, fetch and parse data into a usable format, and report status/failure to the game.
It is generic, so we can plug any data type (T) — a weather report, a joke, or even a JSON string.

**High-level class - APIManager:**
Acts as a controller that manages all API services and exposes results to the game entities.
The game interacts only with this class, not individual APIs.

**TriviaAPIService:**
Implements ExternalAPIService<TriviaQuestion>
Connects to Open Trivia DB, manages session tokens, caching, and JSON parsing.

**Interface - APINetworkClient:**
Abstracts HTTP/JSON fetching logic from the service.

**TriviaNetworkClient:**
Implements APINetworkClient.
Perform real API requests.

**Interface - DataParser<T>:**
Interface defining how to decode raw API responses into usable objects.

**TriviaParser:**
Implements DataParser.
Converts JSON data into a list of TriviaQuestion objects.

**TriviaQuestion:**
Holds question, options, and correct answer.

**MysteryScholar:**
Extends Actor.
NPC that will trigger trivia challenge by calling TriviaChallengAction.

**TriviaChallengAction:**
Extends Action.
Handles the question, user input, and outcome.

**TriviaRewardSystem:**
Handles the application of rewards and punishments for trivia outcomes.

**Interface - EffectStrategy:**
Defines common method applyEffect(Actor actor) for RewardStrategy and PunishmentStrategy

**Interface - RewardStrategy:**
Extends EffectStrategy.
To apply a positive effect when the player answers correctly.

**Interface - PunishmentStrategy:**
Extends EffectStrategy.
To apply a negative effect when the player answers wrongly.

**HealReward:**
Implements RewardStrategy.
Processing health increase.

**HealthLossPunishment:**
Implements PunishmentStrategy.
Processing health decrease.

**How API Integration Works**

API Source
- API Used: Open Trivia DB
- Access Type: Public, no API key required (keyless)
- Request Example: https://opentdb.com/api.php?amount=10&category=9&difficulty=easy&encode=url3986

Integration Steps
1. When the Scholar interacts with the player, the game triggers TriviaChallengeAction.
2. TriviaChallengeAction calls APIManager, which delegates to TriviaAPIService.
3. TriviaAPIService:
    - Fetches trivia questions using TriviaNetworkClient.
    - Parses them using TriviaParser into TriviaQuestion objects.
    - Caches them locally to minimize API calls.
4. The chosen question is displayed to the player, and their response determines whether a reward or punishment is applied via the Effect Strategy system.

**How to Run**
1. Run the game. The Mystery Scholar will spawn on the map.
2. Every 5 turn, interact with the scholar to trigger a live trivia challenge.
3. Answer the question and observe the outcome.

**Unittest**

TriviaAPIServiceTest:
- Normal case: testFetchDataReturnsQuestionOnSuccess()

   Successfully fetches and parses questions

- Edge case: testTokenResetTriggeredWhenResponseCodeIsFour()

   Token exhausted (response code 4) triggers reset
   
- Failure case: testFetchDataReturnsFallbackOnFailure()

   Network failure returns fallback question without crash

Refer javadoc in TriviaAPIServiceTest for more details.

## Contribution Log:
https://docs.google.com/spreadsheets/d/16ePII8UrmL9jQURRNBG12nkbc75r4hQvJ4nVbP08CKc/edit?gid=1582995291#gid=1582995291

