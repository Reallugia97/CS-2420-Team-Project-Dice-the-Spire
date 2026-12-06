```mermaid
classDiagram
    direction TB

    namespace application {
        class Main {
            +start(Stage stage) void
        }
        class GameController {
            -MapGenerator mapGenerator
            -int currentNode
            -Set~Integer~ visited
            -Player player
            -MysteryEvent mysteryEvent
            -Battle currentBattle
            +startNewGame() void
            +showMainMenu() void
            +showMap() void
            -showGameOver() void
            -startBattle(EnemyType tier) void
            +finishBattle() void
            -onNodeSelected(int vertex) void
            +getPlayer() Player
            +getMysteryEvent() MysteryEvent
            +getCurrentFloor() int
            +getBattle() Battle
        }
        class SceneManager {
            -double DESIGN_W
            -double DESIGN_H
            -Set~String~ NO_HUD
            -HudView hud
            +bindHud(Player player) void
            +switchTo(String fxmlName) void
            +switchToAfterDelay(String fxmlName, double seconds) void
            +setRoot(Parent root) void
            +setRoot(Parent root, boolean showHud) void
        }
    }

    namespace entity {
        class Player {
            -int maxHealth
            -int currentHealth
            -int block
            -Map~Stat,Integer~ stats
            -Set~Weapon~ weapons
            -DiceRoll lastRoll
            -boolean deathReported
            -boolean holdUpdates
            +attack() int
            +defend() int
            +heal() int
            +heal(int i) void
            +takeDamage(int i) int
            +addBlock(int amount) void
            +clearBlock() void
            +getBlock() int
            +getMaxHealth() int
            +getCurrentHealth() int
            +changeMaxHealth(int amount) void
            +get(Stat stat) int
            +change(Stat stat, int amount) void
            +getLastRoll() DiceRoll
            +addWeapon(Weapon weapon) void
            +getBestWeapon() Weapon
            +setOnChange(Runnable listener) void
            +setOnDeath(Runnable onDeath) void
            +holdUpdates(boolean hold) void
        }
        class Stat {
            <<enumeration>>
            GOLD
            ATTACK_DICE
            HEAL_DICE
            DEFEND_DICE
            ATTACK_MODIFIER
            HEAL_MODIFIER
            DEFEND_MODIFIER
            +getMin() int
        }
        class Weapon {
            <<enumeration>>
            DAGGER
            AXE
            SWORD
            GREATSWORD
            KATANA
        }
        class Battle {
            +int ACTIONS_PER_TURN$
            -Player player
            -Enemy enemy
            -Map~Stat,Integer~ diceAtStart
            -List~DiceRoll~ rolls
            -int actionsLeft
            -boolean enemyTurnPending
            -boolean over
            -boolean playerWon
            -List~RewardItem~ rewardOptions
            +attack() List~String~
            +defend() List~String~
            +heal() List~String~
            +enemyTurn() List~String~
            +drainRolls() List~DiceRoll~
            +getEnemy() Enemy
            +isEnemyTurnPending() boolean
            +isOver() boolean
            +playerWon() boolean
            +getActionsLeft() int
            +getRewardOptions() List~RewardItem~
        }
        class Enemy {
            -String name
            -EnemyType tier
            -int maxHealth
            -int currentHealth
            -int level
            -int turn
            -List~Stat~ debuffStats
            -EnemyAction nextAction
            -DiceRoll lastRoll
            +takeTurn(Player target) String
            +takeDamage(int amount) void
            +isDead() boolean
            +getNextAction() EnemyAction
            +getName() String
            +getTier() EnemyType
            +getMaxHealth() int
            +getCurrentHealth() int
            +getLastRoll() DiceRoll
        }
        class Enemies {
            <<utility>>
            +create(EnemyType tier, int level) Enemy
        }
        class EnemyType {
            <<enumeration>>
            MINION
            ELITE
            BOSS
            +getHealthMult() double
            +getDamageMult() double
        }
        class EnemyAction {
            <<interface>>
            +describe() String
            +perform(Player target) String
        }
        class AttackAction {
            <<record>>
            int diceCount
            int diceSides
            int bonus
            +roll() DiceRoll
            +perform(Player target, DiceRoll roll) String
        }
        class DebuffAction {
            <<record>>
            Stat stat
            double percent
        }
        class DiceRoll {
            <<record>>
            boolean byPlayer
            int sides
            List~Integer~ values
            int bonus
        }
        class Reward {
            <<utility>>
            +shopStock() List~RewardItem~
            +minionRewards() List~RewardItem~
            +eliteRewards() List~RewardItem~
            +bossRewards(String bossName) List~RewardItem~
            +tierOf(RewardItem item) Tier
            +apply(RewardItem item, Player player) void
            +describe(RewardItem item, Player player) String
            +rollPrice(Tier tier) int
        }
        class Tier {
            <<enumeration>>
            LOW
            MEDIUM
            HIGH
            BOSS
        }
        class RewardItem {
            <<record>>
            String name
            Stat buffType
            int buffAmount
        }
    }

    namespace map {
        class MapGenerator {
            -int depth
            -Digraph graph
            -EventType[] types
            -int[] levelOf
            -int[] indexOf
            +generate() void
            +getDepth() int
            +levelOf(int v) int
            +indexOf(int v) int
            +levelSize(int level) int
            +getType(int v) EventType
            +isBoss(int v) boolean
            +bossNode() int
            +getStartNodes() List~Integer~
            +getNextNodes(int v) List~Integer~
        }
    }

    namespace event {
        class EventType {
            <<enumeration>>
            MINION
            ELITE
            SHOP
            BOSS
            MYSTERY
            REST
        }
        class MysteryEvent {
            -Queue~Scenario~ eventPool
            -List~Choice~ choices
            -Scenario scenario
            -String description
            -int redives
            -boolean finished
            +fillPool() void
            +start(Player player) void
            +getScenario() Scenario
            +getDescription() String
            +getChoices() List~Choice~
            +isFinished() boolean
        }
        class Scenario {
            <<enumeration>>
            BLACKSMITH
            SUNKEN_TREASURE
            POTION
        }
        class Choice {
            <<record>>
            String label
            Supplier~String~ action
            +run() String
        }
    }

    namespace ui {
        class GameAware {
            <<interface>>
            +setGame(GameController game) void
        }
        class MainMenu {
            -GameController game
            -openMap() void
            -quitGame() void
        }
        class MapView {
            -MapGenerator gen
            +MapView(MapGenerator gen, int currentNode, Set~Integer~ visited, Consumer~Integer~ onNodeSelected, Runnable onBack)
        }
        class BattleView {
            -GameController game
            -Player player
            -Battle battle
            -Enemy enemy
            -act(Supplier action) void
            -resolve(Supplier action, Runnable then) void
            -show(List~String~ lines) void
            -log(List~String~ lines) void
            -refresh() void
            -showDice(List~DiceRoll~ rolls, Runnable onDone) void
            -makeDie(DiceRoll roll, int value, Runnable onLanded) Label
            -showRewards() void
        }
        class ShopView {
            -GameController game
            -Player player
            -List~RewardItem~ stock
            -List~RewardCard~ cards
            -List~Integer~ prices
            -boolean[] sold
            -buy(int index) void
            +exitShop() void
        }
        class MysteryView {
            -GameController game
            -MysteryEvent event
            -showChoices() void
            -titleOf(Scenario s) String
        }
        class RestView {
            -GameController game
            -Player player
            -int upgradeAmount
            +upgradeAttack() void
            +upgradeHeal() void
            +upgradeDefence() void
            +rest() void
        }
        class Victory {
            -GameController game
            -addDie(String name, int sides, int bonus) void
            -playAgain() void
            -returnToMenu() void
        }
        class GameOver {
            -GameController game
            -returnToMenu() void
        }
        class HudView {
            -Player player
            +bind(Player player) void
            -refresh() void
        }
        class RewardCard {
            -RewardItem item
            -Button button
            +refresh(Player player) void
            +getItem() RewardItem
            +getButton() Button
        }
        class ImageLoader {
            <<utility>>
            +load(String path) Image
        }
    }

    Main ..> GameController : creates
    GameController *-- SceneManager
    GameController o-- Player
    GameController o-- MapGenerator
    GameController o-- MysteryEvent
    GameController o-- Battle
    GameController ..> Enemies : creates enemies
    GameController ..> MapView : shows
    SceneManager *-- HudView
    SceneManager ..> GameAware : passes GameController

    Player *-- Stat
    Player *-- Weapon
    Player ..> DiceRoll : records last roll
    Battle o-- Player
    Battle o-- Enemy
    Battle ..> DiceRoll
    Battle ..> Reward : rolls rewards
    Battle ..> RewardItem
    Enemy --> EnemyType
    Enemy o-- EnemyAction
    Enemy ..> DiceRoll
    EnemyAction <|.. AttackAction
    EnemyAction <|.. DebuffAction
    AttackAction ..> DiceRoll
    AttackAction ..> Player : damages
    DebuffAction --> Stat
    DebuffAction ..> Player : weakens
    Enemies ..> Enemy : builds
    Enemies ..> EnemyType
    RewardItem --> Stat
    Reward *-- Tier
    Reward ..> RewardItem
    Reward ..> Player : applies to

    MapGenerator --> EventType
    MysteryEvent *-- Scenario
    MysteryEvent *-- Choice
    MysteryEvent ..> Player

    GameAware <|.. MainMenu
    GameAware <|.. BattleView
    GameAware <|.. ShopView
    GameAware <|.. MysteryView
    GameAware <|.. RestView
    GameAware <|.. Victory
    GameAware <|.. GameOver
    MapView --> MapGenerator
    MapView ..> EventType
    BattleView --> GameController
    BattleView --> Battle
    BattleView ..> DiceRoll : animates
    BattleView ..> RewardCard
    ShopView ..> RewardCard
    ShopView ..> Reward
    MysteryView --> MysteryEvent
    MysteryView ..> ImageLoader
    RestView ..> Player : upgrades
    Victory ..> Player : shows final dice
    RewardCard --> RewardItem
    HudView ..> Player : observes
```
