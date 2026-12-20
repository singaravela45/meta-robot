# Troubleshooting

| Symptom | Likely cause | Fix |
|---|---|---|
| Page shows "robot unreachable" | `robot-controller` is not running or crashed at start | Run `journalctl -u robot-controller` and check the pin and libgpiod errors it prints |
| Controller fails with a `gpiod` import error | `python3-gpiod` missing, or libgpiod 1.x on the image | Confirm the package is in the image; the code needs the libgpiod 2.x bindings |
| One side spins backward | Motor wires or mounting reversed | Set `INVERT_LEFT` or `INVERT_RIGHT` to `True` |
| Left and right are swapped | Left motors on OUT3 and OUT4 | Swap the two motor pairs, or swap the pin numbers in the config |
| Build stops with `WIFI_SSID is not set` | Wi-Fi file missing from the kas command | Build with `kas build kas-robot.yml:kas-wifi.yml` |
| Motors stop after 3 seconds while holding a button | Commands are not arriving | Check the Wi-Fi signal; the page resends every 500 ms |
