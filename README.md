# Лабораторная работа. UML-моделирование
## «Университетская информационная система»

### Описание
Реализована объектно-ориентированная модель университетской информационной системы на языке Java в соответствии с требованиями лабораторной работы.

Система включает:
- иерархию сотрудников (Employee → AdministrativeEmployee, Dean, ResearchAssociate → Lecturer)
- структуру университета (Faculty, Institute)
- учебные курсы (Course), проекты (Project) и участие в них (Participation)
- студентов (Student)

### Структура проекта
<img width="270" height="387" alt="image" src="https://github.com/user-attachments/assets/f63b8d0b-cf57-4a99-8116-00e7302de6fc" />

### Диаграммы

#### 1. Диаграмма классов (до реинжиниринга)
<img width="704" height="567" alt="image" src="https://github.com/user-attachments/assets/526cb147-5dbd-41cf-a514-7bd73768d394" />

#### 1. Диаграмма классов (после реинжиринга)
<img width="2010" height="1524" alt="Class Diagram1" src="https://github.com/user-attachments/assets/3f35e1f5-6b7e-431e-9ccb-9aab158ff75c" />


#### 2. Диаграмма прецедентов
<img width="414" height="505" alt="image" src="https://github.com/user-attachments/assets/b779b6ea-a08f-478b-854d-7b56df4c14f1" />


Отображает основных актёров системы (Администратор, Научный сотрудник, Преподаватель, Студент) и ключевые прецеденты.

#### 3. Диаграмма последовательностей
<img width="601" height="415" alt="Sequence Diagram" src="https://github.com/user-attachments/assets/6aa66b26-7e70-4a69-b01d-363b818b518b" />


Показывает взаимодействие объектов при записи студента на курс.

#### 4. Диаграмма активностей
<img width="920" height="654" alt="скр5" src="https://github.com/user-attachments/assets/6d33e9e8-1163-491b-87b9-f72e82139542" />


Описывает процесс записи студента на курс (от входа в систему до завершения обучения).

### Выполнение программы
<img width="1010" height="697" alt="image" src="https://github.com/user-attachments/assets/c6cb61ea-36f2-4440-8654-dbfeea9f819d" />


Программа создаёт факультет ФКН, несколько кафедр, назначает декана, добавляет научных сотрудников и выводит информацию о структуре факультета и сотрудниках.

### Как запустить
```bash
javac -encoding UTF-8 *.java
java Main
