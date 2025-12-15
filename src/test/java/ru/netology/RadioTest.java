package ru.netology;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {

    // --- Тесты на установку станции через сеттер (setCurrentStation) ---

    @Test
    void shouldSetStationWithinRange() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        assertEquals(5, radio.getCurrentStation());
    }

    @Test
    void shouldSetStationToMinBoundary() {
        Radio radio = new Radio();
        radio.setCurrentStation(0);
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldSetStationToMaxBoundary() {
        Radio radio = new Radio();
        radio.setCurrentStation(9);
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationAboveMax() {
        Radio radio = new Radio();
        radio.setCurrentStation(9); // Устанавливаем текущую 9
        radio.setCurrentStation(10); // Пытаемся установить 10
        assertEquals(9, radio.getCurrentStation()); // Должна остаться 9
    }

    @Test
    void shouldNotSetStationBelowMin() {
        Radio radio = new Radio();
        radio.setCurrentStation(5); // Устанавливаем текущую 5
        radio.setCurrentStation(-1); // Пытаемся установить -1
        assertEquals(5, radio.getCurrentStation()); // Должна остаться 5
    }

    // --- Тесты на переключение кнопкой next() ---

    @Test
    void shouldSwitchToNextStationNormally() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        radio.next();
        assertEquals(6, radio.getCurrentStation());
    }

    @Test
    void shouldSwitchToZeroFromMax() {
        Radio radio = new Radio();
        radio.setCurrentStation(9); // Максимальная
        radio.next(); // Нажимаем next
        assertEquals(0, radio.getCurrentStation()); // Должна стать 0
    }

    // --- Тесты на переключение кнопкой prev() ---

    @Test
    void shouldSwitchToPrevStationNormally() {
        Radio radio = new Radio();
        radio.setCurrentStation(5);
        radio.prev();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldSwitchToMaxFromZero() {
        Radio radio = new Radio();
        radio.setCurrentStation(0); // Минимальная
        radio.prev(); // Нажимаем prev
        assertEquals(9, radio.getCurrentStation()); // Должна стать 9
    }


    // --- Тесты на увеличение громкости (increaseVolume) ---

    @Test
    void shouldIncreaseVolumeNormally() {
        Radio radio = new Radio();
        radio.setCurrentVolume(5);
        radio.increaseVolume();
        assertEquals(6, radio.getCurrentVolume());
    }

    @Test
    void shouldNotIncreaseVolumeAboveMax() {
        Radio radio = new Radio();
        radio.setCurrentVolume(10); // Максимальная громкость
        radio.increaseVolume(); // Пытаемся увеличить
        assertEquals(10, radio.getCurrentVolume()); // Должна остаться 10
    }

    @Test
    void shouldIncreaseVolumeToMaxBoundary() {
        Radio radio = new Radio();
        radio.setCurrentVolume(9);
        radio.increaseVolume();
        assertEquals(10, radio.getCurrentVolume());
    }


    // --- Тесты на уменьшение громкости (decreaseVolume) ---

    @Test
    void shouldDecreaseVolumeNormally() {
        Radio radio = new Radio();
        radio.setCurrentVolume(5);
        radio.decreaseVolume();
        assertEquals(4, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseVolumeBelowMin() {
        Radio radio = new Radio();
        radio.setCurrentVolume(0); // Минимальная громкость
        radio.decreaseVolume(); // Пытаемся уменьшить
        assertEquals(0, radio.getCurrentVolume()); // Должна остаться 0
    }

    @Test
    void shouldDecreaseVolumeToMinBoundary() {
        Radio radio = new Radio();
        radio.setCurrentVolume(1);
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    // --- Дополнительные тесты для JaCoCo (покрытие сеттера громкости) ---
    // Так как setVolume имеет свою логику if/else, ее тоже нужно покрыть.

    @Test
    void shouldSetVolumeWithinRange() {
        Radio radio = new Radio();
        radio.setCurrentVolume(7);
        assertEquals(7, radio.getCurrentVolume());
    }

    @Test
    void shouldSetVolumeToMin() {
        Radio radio = new Radio();
        radio.setCurrentVolume(-5); // Пытаемся установить -5
        assertEquals(0, radio.getCurrentVolume()); // Должна стать 0
    }

    @Test
    void shouldSetVolumeToMax() {
        Radio radio = new Radio();
        radio.setCurrentVolume(15); // Пытаемся установить 15
        assertEquals(10, radio.getCurrentVolume()); // Должна стать 10
    }
}