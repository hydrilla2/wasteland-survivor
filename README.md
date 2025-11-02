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
Contribution Log:
https://docs.google.com/spreadsheets/d/16ePII8UrmL9jQURRNBG12nkbc75r4hQvJ4nVbP08CKc/edit?gid=1582995291#gid=1582995291

