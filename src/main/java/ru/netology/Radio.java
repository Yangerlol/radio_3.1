package ru.netology;

public class Radio {
    // Поля: приватные, чтобы управлять доступом
    private int currentStation; // Номер текущей радиостанции (0-9)
    private int currentVolume;  // Уровень громкости звука (0-10)

    // --- Управление радиостанцией (0-9) ---

    // Геттер для получения текущей станции
    public int getCurrentStation() {
        return currentStation;
    }

    /**
     * Устанавливает номер радиостанции.
     * Номер станции должен быть в пределах от 0 до 9.
     * Если передано недопустимое значение, станция не меняется.
     */
    public void setCurrentStation(int newCurrentStation) {
        if (newCurrentStation < 0) {
            return;
        }
        if (newCurrentStation > 9) {
            return;
        }
        this.currentStation = newCurrentStation;
    }

    /**
     * Переключает на следующую радиостанцию.
     * Если текущая станция 9, то переключает на 0.
     */
    public void next() {
        if (currentStation == 9) {
            currentStation = 0;
        } else {
            currentStation = currentStation + 1;
        }
    }

    /**
     * Переключает на предыдущую радиостанцию.
     * Если текущая станция 0, то переключает на 9.
     */
    public void prev() {
        if (currentStation == 0) {
            currentStation = 9;
        } else {
            currentStation = currentStation - 1;
        }
    }

    // --- Управление громкостью (0-10) ---

    // Геттер для получения текущей громкости
    public int getCurrentVolume() {
        return currentVolume;
    }

    // Сеттер для установки громкости (для тестов или прямого указания)
    // Хотя в задании прямого сеттера не требовалось, он полезен для инициализации.
    public void setCurrentVolume(int newCurrentVolume) {
        if (newCurrentVolume < 0) {
            currentVolume = 0;
            return;
        }
        if (newCurrentVolume > 10) {
            currentVolume = 10;
            return;
        }
        this.currentVolume = newCurrentVolume;
    }

    /**
     * Увеличивает громкость на 1.
     * Если громкость достигла 10, остается 10.
     */
    public void increaseVolume() {
        if (currentVolume < 10) {
            currentVolume = currentVolume + 1;
        }
        // else - если уже 10, ничего не происходит (остается 10)
    }

    /**
     * Уменьшает громкость на 1.
     * Если громкость достигла 0, остается 0.
     */
    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
        }
        // else - если уже 0, ничего не происходит (остается 0)
    }
}