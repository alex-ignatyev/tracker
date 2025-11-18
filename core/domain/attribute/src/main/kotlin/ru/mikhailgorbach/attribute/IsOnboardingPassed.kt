package ru.mikhailgorbach.attribute

import ru.mikhailgorbach.attribute.base.AttributeField.BooleanField
import ru.mikhailgorbach.attribute.base.AttributeProvider
import javax.inject.Inject

class IsOnboardingPassed @Inject constructor(
    provider: AttributeProvider
) : BooleanField("isOnboardingPassed", false, provider)