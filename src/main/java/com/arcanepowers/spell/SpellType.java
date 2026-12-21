package com.arcanepowers.spell;

public enum SpellType {

    FLIGHT(
        "Полёт",
        "Позволяет свободно летать.",
        "Спрыгнуть с большой высоты и пережить падение.",
        600
    ),

    TORNADO(
        "Торнадо",
        "Создаёт мощный магический вихрь.",
        "Пережить грозу и победить трёх враждебных мобов.",
        900
    ),

    TELEPORT(
        "Телепортация",
        "Перемещает игрока в другое место.",
        "Впервые воспользоваться жемчугом Края.",
        400
    ),

    FROST(
        "Лёд",
        "Замораживает область вокруг игрока.",
        "Провести время на поверхности ледяного озера.",
        700
    ),

    FIREBALL(
        "Огненный шар",
        "Позволяет запускать магические огненные шары.",
        "Побывать в Незере и вернуться в обычный мир.",
        500
    ),

    SHIELD(
        "Магический щит",
        "Создаёт защитный магический барьер.",
        "Пережить атаки нескольких разных враждебных мобов.",
        800
    ),

    HEAL(
        "Исцеление",
        "Восстанавливает здоровье игрока.",
        "Собрать редкие природные ресурсы.",
        1000
    ),

    LIGHTNING(
        "Молния",
        "Вызывает магический разряд молнии.",
        "Пережить грозу на вершине высокой горы.",
        600
    ),

    INVISIBILITY(
        "Невидимость",
        "Делает игрока невидимым на время.",
        "Провести время в тёмной пещере.",
        800
    );

    private final String displayName;
    private final String description;
    private final String unlockCondition;
    private final int cooldown;

    SpellType(
        String displayName,
        String description,
        String unlockCondition,
        int cooldown
    ) {
        this.displayName = displayName;
        this.description = description;
        this.unlockCondition = unlockCondition;
        this.cooldown = cooldown;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    public String getUnlockCondition() {
        return unlockCondition;
    }

    public int getCooldown() {
        return cooldown;
    }
}
