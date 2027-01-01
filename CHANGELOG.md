# Changelog

## 1.2.1-BETA+1.20.1-fix4

### Added
- JEI and EMI page for the thermoelectric generator: cold block, generator, hot block and E/t. The displayed block is paired with blue ice (hot blocks) or a magma block (cold blocks).
- Sneak + right-click with a `#c:tools/wrench` or `#c:wrenches` item picks up a generator with its items, fluid, current fuel and energy.
- 18 recipe unlock advancements.
- French texts for the new page.

### Changed
- Generators have a hardness of 3.0 and a blast resistance of 6.0, like deepslate, and can be mined with any pickaxe.
- New icon.

### Fixed
- `interact_cursor_with_tank` is only accepted if the player has the screen of that generator open and is in range.
- Energy of dragon's breath and the wither rose: 40690 -> 40960. Dragon head: 4069000 -> 4096000.
- The stored energy is kept when a generator is broken with a pickaxe, and is shown in the tooltip.
