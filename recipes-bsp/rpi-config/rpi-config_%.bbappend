# Hardware PWM for the L298N enable pins: GPIO18 -> PWM0 (ENA), GPIO19 -> PWM1 (ENB)
RPI_EXTRA_CONFIG:append = "\ndtoverlay=pwm-2chan,pin=18,func=2,pin2=19,func2=2\n"
