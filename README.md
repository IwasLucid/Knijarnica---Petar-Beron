# Книжарница "Петър Берон"

Курсов проект по Визуално програмиране с Java на настолно приложение (Java, Maven, Swing, SQLite) за измислената книжарница "Петър Берон".

## Екип 
- 37 групаа
- Григор Николов, ф.н.128052
- Георги Стоянов, ф.н 127905
- Димитар Милков, ф.н 127965

## Стартиране
1. `git clone <линк към хранилището>`
2. NetBeans → File → Open Project → папката `bookStore`
3. Run (F6). Базата `bookstore.db` е в главната папка и не се изисква друга настройка.

## Тестови акаунти
| Роля | Потребител | Парола |
|------|-----------|--------|
| Служител | admin | admin123 |
| Служител | ivan | ivan123 |
| Клиент | georgi | georgi1 |
| Клиент | elena | elena1 |

## Структура
| Файл | Какво прави |
|------|-------------|
| `Connect` | една връзка към bookstore.db |
| `User`, `Book`, `Order` | модел класове |
| `UserRepository`, `BookRepository`, `OrderRepository` | всички SQL заявки |
| `LoginForm` | вход; `main()` е тук |
| `RegistrationForm` | за регистрация на потребители|
| `AdminForm` | екран на служителя |
| `ClientForm` | екран на клиента |
| `Images` | зарежда снимки от `src/main/resources/images` с getResource |
| `ClockWorker` | бонус: часовник със SwingWorker |
| `CsvExport` | бонус: експорт на книгите в CSV |
|