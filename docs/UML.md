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
            +showSettings() void
            +finishBattle() void
            +getPlayer() Player
            +getMysteryEvent() MysteryEvent
            +getBattle() Battle
            +getCurrentFloor() int
        }
        class SceneManager {
            -double DESIGN_W
            -double DESIGN_H
            -HudView hud
            +bindHud(Player player) void
            +switchTo(String fxmlName) void
            +switchToAfterDelay(String fxmlName, double seconds) void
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
            +attack() int
            +defend() int
            +heal() int
            +heal(int amount) void
            +takeDamage(int amount) int
            +addBlock(int amount) void
            +clearBlock() void
            +get(Stat stat) int
            +change(Stat stat, int amount) void
            +changeMaxHealth(int amount) void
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
            +isEnemyTurnPending() boolean
            +isOver() boolean
            +playerWon() boolean
            +getActionsLeft() int
            +getEnemy() Enemy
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
            +getLastRoll() DiceRoll
            +getName() String
            +getTier() EnemyType
            +getMaxHealth() int
            +getCurrentHealth() int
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
        class RestEvent {
            -int upgradeAmount
            +upgradeAttack(Player player) void
            +upgradeHeal(Player player) void
            +upgradeDefence(Player player) void
            +rest(Player player) void
        }
    }

    namespace ui {
        class GameAware {
            <<interface>>
            +setGame(GameController game) void
        }
        class MainMenu {
            -openMap() void
            -openSettings() void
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
            -attack() void
            -defend() void
            -heal() void
            -act(Supplier action) void
            -resolve(Supplier action, Runnable then) void
            -showDice(List~DiceRoll~ rolls, Runnable onDone) void
            -showRewards() void
            -refresh() void
        }
        class ShopView {
            -List~RewardItem~ stock
            -List~RewardCard~ cards
            -List~Integer~ prices
            -boolean[] sold
            -buy(int index) void
            +exitShop() void
        }
        class MysteryView {
            -MysteryEvent event
            -showChoices() void
        }
        class RestView {
            -Player player
            -RestEvent restEvent
            +upgradeAttack() void
            +upgradeHeal() void
            +upgradeDefence() void
            +rest() void
        }
        class GameOver {
            -returnToMenu() void
        }
        class HudView {
            -Player player
            +bind(Player player) void
        }
        class RewardCard {
            -RewardItem item
            +refresh(Player player) void
            +getButton() Button
            +getItem() RewardItem
        }
        class ImageLoader {
            <<utility>>
            +load(String path) Image
        }
    }

    %% application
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

    %% entity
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

    %% map and event
    MapGenerator --> EventType
    MysteryEvent *-- Scenario
    MysteryEvent *-- Choice
    MysteryEvent ..> Player
    RestEvent ..> Player

    %% ui
    GameAware <|.. MainMenu
    GameAware <|.. BattleView
    GameAware <|.. ShopView
    GameAware <|.. MysteryView
    GameAware <|.. RestView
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
    RestView --> RestEvent
    RewardCard --> RewardItem
    HudView ..> Player : observes
```
