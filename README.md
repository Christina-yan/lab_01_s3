# Лабораторная работа № 10. Графические приложения на JavaFX

## **ФИО:** Дабагян Кристина Кареновна 
## **Группа:** ФИТ-251

## Требования к окружению
- **JDK 25** (или JDK 21+)
- **Maven 3.8+**

JavaFX подтягивается автоматически через Maven. Устанавливать JavaFX SDK отдельно **не требуется**.

## Структура

    lab_01_s3/
    ├── pom.xml
    ├── README.md
    └── src/
        ├── main/
        │   ├── java/
        │   │   ├── geometry2d/          
        │   │   │   ├── Figure.java
        │   │   │   ├── Circle.java
        │   │   │   ├── Rectangle.java
        │   │   │   └── exceptions/
        │   │   │       ├── InvalidFigureParameterException.java
        │   │   │       └── InvalidFigureRecordException.java
        │   │   ├── app/
        │   │   │   ├── Main.java        
        │   │   │   ├── calculator/      
        │   │   │   │   ├── CalculatorApp.java
        │   │   │   │   └── CalculatorController.java
        │   │   │   └── shapes/          
        │   │   │       ├── DrawableShape.java
        │   │   │       ├── DrawableCircle.java
        │   │   │       ├── DrawableRectangle.java
        │   │   │       ├── ShapesApp.java
        │   │   │       └── ShapesController.java
        │   └── resources/
        │       └── app/
        │           ├── calculator.fxml
        │           └── shapes.fxml

## Сборка проекта

В корневой папке проекта выполните:
    
    mvn clean package