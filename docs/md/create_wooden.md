# Create Wooden

Status legend: todo -> implemented -> done. Ask for testing before moving from implemented to done.

## Features

| Feature | Status | Notes |
| --- | --- | --- |
| Create mod addon base setup | implemented | Forge + Create dependency, mod id, registries, configs. |
| Wooden Small Cog block | implemented | Wooden kinetic component. |
| Wooden Big Cog block | implemented | Wooden kinetic component. |
| Wooden Shaft block | implemented | Wooden kinetic component. |
| Stress impact per wooden cog | implemented | Default = 1/8 of a Water Wheel's capacity. Configurable. |
| Speed-based breaking | implemented | Safe at <=16 rpm; at 256 rpm = 1 break per 1024 rotations. Configurable curve. |
| Stress-based breaking | implemented | Safe below 4 Water Wheels total; at 12 = 1 break per 1024 rotations. Configurable curve. |
| Textures + models | implemented | Create base models/textures; piston extension texture for axes. |
| Configurable values and ratios | implemented | Expose all stress/speed/break tuning in config. |
