package com.ecommerce.automation.enums;

/**
 * Enumeration for different wait strategies
 */
public enum WaitStrategy {
    CLICKABLE,
    PRESENCE,
    VISIBLE,
    INVISIBLE,
    TEXT_TO_BE_PRESENT,
    TITLE_CONTAINS,
    TITLE_IS,
    URL_CONTAINS,
    URL_TO_BE,
    FRAME_TO_BE_AVAILABLE,
    ALERT_IS_PRESENT,
    ELEMENT_TO_BE_SELECTED,
    STALENESS_OF,
    ATTRIBUTE_CONTAINS,
    ATTRIBUTE_TO_BE,
    NUMBER_OF_ELEMENTS_TO_BE,
    NUMBER_OF_ELEMENTS_TO_BE_MORE_THAN,
    NUMBER_OF_ELEMENTS_TO_BE_LESS_THAN
}