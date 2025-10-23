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

# Assignment 2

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

# Req 5: The Mystery Scholar

In the quiet corners of the world, a mysterious figure known only as The Scholar appears without warning. 
Cloaked in flowing robes and carrying ancient scrolls, he roams the lands of Forest, Plains, and beyond, 
seeking curious adventurers who crave wisdom more than wealth.

When the player encounters The Scholar and chooses to speak with him, he poses a trivia question — not from 
the world of the game, but from the real world, fetched live through the Open Trivia Database (Open Trivia DB API).

Each question is random, unpredictable, and drawn from a vast collection of global knowledge. 
The player must think carefully before answering — for The Scholar rewards intelligence but punishes ignorance.

**Gameplay Flow**
1. **Encounter**
   - The *Mystery Scholar* spawns randomly on the game maps.
   - When the player interacts, the game fetches a live trivia question using the Open Trivia DB API.
   - The question includes multiple-choice answers shown in the console.

2. **Challenge**
   - The player selects an answer.
   - The system compares it with the correct answer returned by the API.

3. **Outcome** (handled by `TriviaRewardSystem`)
   - **Correct Answer:**  
     The Scholar smiles and offers a choice:
       - Recover 10 Health Points, or
       - Receive a Magic Potion, which increases the player’s **hitRate** after drinking.

   - **Incorrect Answer:**  
     The Scholar frowns and lets the player choose their punishment:
       - Lose 5 Health Points, or
       - Become Cursed — unable to attack for 3 turns.

The following provides a summary of each new classes introduced in this requirement:

**Interface - ExternalAPIService<T>:**
  An abstraction for any external API integration in the game. 
  It handle communication with an external API, fetch and parse data into a usable format, and report status/failure to the game.
  It is generic, so we can plug any data type (T) — a weather report, a joke, or even a JSON string. 

**High-level class - APIManager:**
  Acts as a controller that coodinates all API services and exposes results to the rest of the game.
  The game interacts only with this class, not individual APIs.

**TriviaAPIService:**
  Implements ExternalAPIService<TriviaQuestion>
  Calls Open Trivia DB API and returns TriviaQuestion.

**TriviaQuestion:**
  Holds question, options, and correct answer.

**MysteryScholar:**
  Extends Actor.
  NPC that will triger trivia challenge by calling TriviaChallengAction.

**TriviaChallengAction:**
  Extends Action.
  Handles the question, user input, and outcome.

**TriviaRewardSystem:**
  Handles the application of rewards and punishments for trivia outcomes.

**Interface - RewardStrategy:**
   To apply a positive effect when the player answers correctly.
   Provide a single apply(Actor player) method that executes the reward.

**Interface - PunishmentStrategy:**
  To apply a negative effect when the player answers wrongly.
  Provide a single apply(Actor player) method that enforces the punishment.

**HealReward:**
  Implements RewardStrategy.
  Processing health increase.

**PotionReward:**
  Implements RewardStrategy.
  Add the potion to inventory.

**HealthLossPunishment:**
  Implements PunishmentStrategy.
  Processing health decrease.

**CursePunishment:**
  Implements PunishmentStrategy.
  Add Status.CURSED to the player. 

**MagicPotion:**
  Extends Item.
  HitRate will be increased after the player drink the potion (add Status.BUFFED_HITRATE).

Contribution Log:
https://docs.google.com/spreadsheets/d/16ePII8UrmL9jQURRNBG12nkbc75r4hQvJ4nVbP08CKc/edit?gid=1582995291#gid=1582995291

