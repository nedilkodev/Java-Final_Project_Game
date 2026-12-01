# Бики і корови (Bulls and Cows)
## Консольна гра на Java.
Логіка: комп'ютер загадує секретне число, а гравець намагається вгадати його за обмежену кількість спроб, отримуючи після кожної спроби підсказку у вигляді "биків" і "корів".

Автор: **Неділько Микита Олегович**

Технологія: Java 21+, лише консоль (без GUI, бази даних, REST API та мереж), без зовнішніх залежностей.
## 1. Правила гри
### 1.1 Число
- Комп'ютер випадково генерує число з **4 цифр**.
- Усі цифри в числі **різні** (наприклад, 1234 - допустимо, а 1122 - ні).
- Число **може** починатия з нуля.
- Гравець не бачить числа до кінця гри.

### 1.2 Хід гри
- Гравець має **10 спроб**.
- У спробі гравець вводить своє припущення (4 різні цифри).
- Комп'ютер порівнює припущення з числом і виводить підсказку:
  - *Бик* - цифра є в секретному числу і стоїть на тій самій позиції
  - *Корова* - цифра є в секретному числі, але **НЕ** стоїть на тій самій позиції.
- Гра триває, доки гравець не вгадає число або не вичерпає всі спроби.

### 1.3 Правила підрахунку
Нехай `secret` - секретне число, а `guess` - припущення.
- bulls = кількість позицій і, для яких `secret[i] == guess[i]`.
- `common` = кількість цифр, які є і в `secret`, і в `guess` (незалежно від позиції).
- `cows = common - bulls`.

Приклад (секретне число = 1234):
| Припущення | Бики | Корови | Пояснення |
| :--- | :--- | :--- | :--- |
| `1243` | 2 | 2 | `1` і `2` на своїх місцях; `4` і `3` — ні |

### 1.4 Правила вводу
Припущення вважається **некоректним**, якщо воно:
- містить не 4 символи;
- містить не лише цифри;
- містить повторювані цифри.

У разі некоректного вводу гра попередить про це і попросить ввести число ще раз (**а сам некоректний ввід не втрачаює спробу**).

## 2. Дії гравція та комп'ютера
### Гравець
- Вводить припущення.

### Комп'ютер
- Генерує секретне число на початку гри.
- Перевіряє коректність введеного припущення.
- Підраховує і виводить кількість биків і корів.
- Веде облік спроб.
- Визначає завершення гри (перемога чи поразка) і виводить фінальне повідомлення.
- У разі поразки розкриває секретне число.

### Послідовність гри
1. Комп'ютер загадує число і виводить привітання та кількість спроб.
2. Гравець вводить припущення.
3. Якщо ввід некоректний - повідомлення про помилку, повернення до кроку 2 (і як вище було сказано - спроба не втрачається).
4. Комп'ютер підраховує бики і корови, збільшує лічильник спроб і виводить результат.
5. Якщо бики = 4 - перемога і гра завершується.
6. Якщо спроби вичерпано, то поразка і гра завершується.
7. Інашке - повернення до кроку 2.

## 3. Умови перемоги, поразки та нічиєї
| Результат | Умова |
| :--- | :--- |
| **Перемога** | Гравець вгадав усі 4 цифри на своїх позиціях (4 бики) не пізніше 10-ї спроби. |
| **Поразка** | Гравець використав усі 10 спроб і не отримав 4 биків. |
| **Нічия** | Не передбачена: гра ведеться проти комп'ютера, і результат завжди або перемога, або поразка. |

## Поза скоупом
Наступне свідомо не реалізується в базовій версії:
- графічний інтерфейс;
- бази даних, збереження прогресу, статистика, таблиця рекордів;
- REST API, мережа, мультиплеєр;
- режим, у якому число загадує гравець, а вгадує комп'ютер;
- вибір складності (інша довжина числа);
- повторний запуск гри без перезапуску програми;
- локалізація та вибір мови інтерфейсу.

### 6.1. Виділені відповідальності (SRP)

| Відповідальність | Інтерфейс → реалізація | Єдина причина для змін |
| :--- | :--- | :--- |
| Правила гри: довжина числа, кількість спроб, перевірка коректності вводу, підрахунок биків і корів, умови перемоги/поразки | `GameRules` → `BullsAndCowsRules` | Змінилися правила гри |
| Генерація секретного числа | `SecretGenerator` → `RandomSecretGenerator` | Змінився спосіб загадування числа |
| Гравець — джерело припущень (введення) | `Player` → `HumanPlayer` | Змінилося джерело ходів (інший спосіб вводу, AI) |
| Виведення повідомлень | `GameDisplay` → `ConsoleGameDisplay` | Змінилося подання (формат тексту, мова, GUI) |
| Стан поточної гри | `GameState` (клас) | Змінилися дані, які потрібно зберігати |
| Результат одного припущення | `GuessResult` (record) | Змінився склад підказки |
| Керування ходом гри | `GameController` | Змінився сценарій гри |
| Складання програми з частин | `Main` | Змінився набір реалізацій |

### 6.2. Інтерфейси та їхні методи

**`GameRules`** — правила гри

| Метод | Призначення |
| :--- | :--- |
| `getSecretLength() : int` | Довжина секретного числа (4) |
| `getMaxAttempts() : int` | Максимальна кількість спроб (10) |
| `isValidGuess(String) : boolean` | Перевіряє, що припущення — це рівно 4 різні цифри |
| `evaluate(String, String) : GuessResult` | Порівнює секретне число з припущенням і повертає кількість биків і корів |
| `isWin(GuessResult) : boolean` | `true`, якщо отримано 4 бики |
| `hasAttemptsLeft(GameState) : boolean` | `true`, якщо спроби ще не вичерпано |

**`SecretGenerator`** — загадування числа

| Метод | Призначення |
| :--- | :--- |
| `generate(int) : String` | Повертає секретне число заданої довжини з різних цифр |

**`Player`** — гравець

| Метод | Призначення |
| :--- | :--- |
| `getGuess() : String` | Повертає чергове припущення гравця «як є» (перевірка коректності — не справа гравця, а `GameRules`) |

**`GameDisplay`** — виведення

| Метод | Призначення |
| :--- | :--- |
| `showWelcome(int, int)` | Привітання: довжина числа і кількість спроб |
| `showAttemptPrompt(int, int)` | Запрошення до вводу: «Спроба N/M. Ваше припущення: » |
| `showInvalidGuess(int)` | Повідомлення про некоректний ввід |
| `showFeedback(GuessResult)` | Виводить «Бики: X, Корови: Y» |
| `showWin(String, int)` | Повідомлення про перемогу (число і кількість спроб) |
| `showLoss(String)` | Повідомлення про поразку з розкриттям числа |

### 6.3. Конкретні класи

| Клас | Реалізує | Поля | Примітки |
| :--- | :--- | :--- | :--- |
| `BullsAndCowsRules` | `GameRules` | `-int SECRET_LENGTH`, `-int MAX_ATTEMPTS` | Чиста логіка, без вводу/виводу |
| `RandomSecretGenerator` | `SecretGenerator` | `-Random random` | `Random` передається через конструктор, тож у тестах можна задати фіксований seed |
| `HumanPlayer` | `Player` | `-Scanner scanner` | Читає рядок із консолі; `Scanner` передається через конструктор |
| `ConsoleGameDisplay` | `GameDisplay` | `-PrintStream out` | Друкує повідомлення у форматі з розділу 4; `PrintStream` передається через конструктор |
| `GameState` | — | `-String secret`, `-int attemptsUsed` | Зберігає секретне число і лічильник використаних спроб |
| `GuessResult` | — | `-int bulls`, `-int cows` | Незмінний (immutable) результат підрахунку |
| `GameController` | — | посилання на 4 інтерфейси (див. 6.4) | Керує ходом гри, сам нічого не вводить, не виводить і не обчислює |
| `Main` | — | — | Точка входу, створює об'єкти і запускає гру |

### 6.4. Залежності та DI (DIP)

`GameController` отримує всі залежності **через конструктор**:

`GameController(SecretGenerator, GameRules, Player, GameDisplay)`

У `Main` відбувається складання програми:

1. створюються `RandomSecretGenerator`, `BullsAndCowsRules`, `HumanPlayer`, `ConsoleGameDisplay`;
2. вони передаються в конструктор `GameController`;
3. викликається `GameController.play()`.

`GameController` ніколи не створює конкретні класи-сервіси сам: він знає лише про інтерфейси. Єдиний об'єкт, який він створює, — `GameState` (простий контейнер даних для кожної нової гри).

**Перевірка DIP за діаграмою:** усі суцільні стрілки від `GameController` ведуть до блоків `<<interface>>` (`SecretGenerator`, `GameRules`, `Player`, `GameDisplay`) і жодна — до конкретних класів. Пунктирні стрілки на конкретні класи є лише в `Main`, який і відповідає за складання.

### 6.5. UML-діаграма класів
```mermaid
classDiagram
    class Main {
        +main()
    }

    class GameController {
        -SecretGenerator secretGenerator
        -GameRules rules
        -Player player
        -GameDisplay display
        +GameController(SecretGenerator, GameRules, Player, GameDisplay)
        +play() : void
    }

    class SecretGenerator {
        <<interface>>
        +generate(int) : String
    }

    class GameRules {
        <<interface>>
        +getSecretLength() : int
        +getMaxAttempts() : int
        +isValidGuess(String) : boolean
        +evaluate(String, String) : GuessResult
        +isWin(GuessResult) : boolean
        +hasAttemptsLeft(GameState) : boolean
    }

    class Player {
        <<interface>>
        +getGuess() : String
    }

    class GameDisplay {
        <<interface>>
        +showWelcome(int, int) : void
        +showAttemptPrompt(int, int) : void
        +showInvalidGuess(int) : void
        +showFeedback(GuessResult) : void
        +showWin(String, int) : void
        +showLoss(String) : void
    }

    class RandomSecretGenerator {
        -Random random
        +generate(int) : String
    }

    class BullsAndCowsRules {
        -int SECRET_LENGTH
        -int MAX_ATTEMPTS
        +getSecretLength() : int
        +getMaxAttempts() : int
        +isValidGuess(String) : boolean
        +evaluate(String, String) : GuessResult
        +isWin(GuessResult) : boolean
        +hasAttemptsLeft(GameState) : boolean
    }

    class HumanPlayer {
        -Scanner scanner
        +getGuess() : String
    }

    class ConsoleGameDisplay {
        -PrintStream out
        +showWelcome(int, int) : void
        +showAttemptPrompt(int, int) : void
        +showInvalidGuess(int) : void
        +showFeedback(GuessResult) : void
        +showWin(String, int) : void
        +showLoss(String) : void
    }

    class GameState {
        -String secret
        -int attemptsUsed
        +getSecret() : String
        +getAttemptsUsed() : int
        +registerAttempt() : void
    }

    class GuessResult {
        <<record>>
        -int bulls
        -int cows
        +bulls() : int
        +cows() : int
    }

    SecretGenerator <|.. RandomSecretGenerator
    GameRules <|.. BullsAndCowsRules
    Player <|.. HumanPlayer
    GameDisplay <|.. ConsoleGameDisplay

    GameController --> SecretGenerator : uses
    GameController --> GameRules : uses
    GameController --> Player : uses
    GameController --> GameDisplay : uses
    GameController ..> GameState : creates
    GameController ..> GuessResult : uses

    GameRules ..> GameState : uses
    GameRules ..> GuessResult : creates
    GameDisplay ..> GuessResult : uses

    Main ..> GameController : creates
    Main ..> RandomSecretGenerator : creates
    Main ..> BullsAndCowsRules : creates
    Main ..> HumanPlayer : creates
    Main ..> ConsoleGameDisplay : creates
```
