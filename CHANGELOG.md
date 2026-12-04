# Changelog

All notable changes to this project are documented in this file.

The changelog format is inspired by [Keep a Changelog](https://keepachangelog.com/en/1.1.0/).

Version numbers follow a three-component scheme inspired by
[Semantic Versioning](https://semver.org/spec/v2.0.0.html).

Daily tags track development progress, while manually created tags represent project milestones.
## [Unreleased]



## Added:


- [`b7a747b`](https://github.com/GonzaStd/noClick/commit/b7a747b24db254a129373e3928322f8ed3c77caf) - Spawn point for each NPC (total 4)
- Waypoints for the paths of each NPC (2 steps for NPC)
- Waypoints for going into a car (2 steps for parkingSlot)
- Hiding spots: behind trees and behind mini food tracks
- Collisionables layer for static objets that are collidable.

- [`a73bfa7`](https://github.com/GonzaStd/noClick/commit/a73bfa75a83384b1066a02f0a310135ea8059eba) Collisionable polygon for StaticCars inside the Tiled Map.

- [`f63040f`](https://github.com/GonzaStd/noClick/commit/f63040f596720f7866d11d21ed5219ad45d8e6d6) - CarKey object to open or close a car with its keycode.
- Some interfaces to "interact" automatically and for avoiding coupling.

- [`66d0aaa`](https://github.com/GonzaStd/noClick/commit/66d0aaaa456a789520cf9e1a558ae4e8df4cb893) - ReadOnlyVector2 class for syncing to a Vector2 that can only be readable (I'm not sure if this is right, maybe a copy is synced too?)

- Implementation of "Positionable" interface on "Collidable" father class

- [`5c2db7d`](https://github.com/GonzaStd/noClick/commit/5c2db7dc8c0d159f25f3f0b366f7f4b0c506b66f) locked/unlocked state with methods to open or unlock, with a key, a code, and depending on signal range.

- [`2553a5c`](https://github.com/GonzaStd/noClick/commit/2553a5c82905d0923aa61ec22f4cbbe09b4f99c2) Timer and TimerText for being able to check time (and show it), for any use.

- [`1578a3b`](https://github.com/GonzaStd/noClick/commit/1578a3ba0ab5b4ecdb640ed10c600429e3bcb0b7) NPC logic, so after 10 seconds four NPCs should spawn on the map and make their routine, going through some waypoints (that exist on Tiled map), giving the NPC a key of their car, assigning a car to each NPC depending on its region (one of the cars has to be the objective one).

- [`84a9054`](https://github.com/GonzaStd/noClick/commit/84a9054aea016dc667e01a72a70a5bfa14a7db10) Important missing dependencies for checking ObjectsCloseIn (Radius or Axis)

- [`c16a5a0`](https://github.com/GonzaStd/noClick/commit/c16a5a053649daf47f237f8886336636de55771f) Automatic initialization of every label type in labels hashmap.

- [`93e61c1`](https://github.com/GonzaStd/noClick/commit/93e61c16f13892e2cf25d8acf4baa1fa5d54b761) Journaling.


## Deleted:


- [`0cb14c5`](https://github.com/GonzaStd/noClick/commit/0cb14c55ffcb58d08e7d07baea559306dddeb8c8) Unused method


## Fixed:


- [`48162fb`](https://github.com/GonzaStd/noClick/commit/48162fb9205bad7a3876c8cafc25cd03b71b6b68) Sometimes it couldn't get a valid NPC because of a bad expression (I'm not sure about this, this is weird)

- [`506875b`](https://github.com/GonzaStd/noClick/commit/506875b9725c629b52cd5bd3bae8b097941dd1d4) Dispose all fonts.

- [`d1f8d15`](https://github.com/GonzaStd/noClick/commit/d1f8d154ee42848df19d4d1ed280827b67482d03) Timer now starts and timer text label is updated so user really sees the time going on.

- [`09954dd`](https://github.com/GonzaStd/noClick/commit/09954dd5fb98b2519ae78438187a885129fee5b4) Now NPCs are correctly drown, updated and moved.

- [`2a61af6`](https://github.com/GonzaStd/noClick/commit/2a61af63eb047ae196858ec7286fa469139467a0) NPCs were not disposing well. Now, they are removed from arrays and correctly disposed when they finish.

- [`b2d64c8`](https://github.com/GonzaStd/noClick/commit/b2d64c8ba070cfe71f404c3864c96b97bd8edeb6) NPCs were going in diagonal to its car.


## Improved:


- [`b57a91b`](https://github.com/GonzaStd/noClick/commit/b57a91b206dfe63b4aeddc4a7e5ede0d99ef29c1) Trying to make sure labels display in the right order, as in some machines when running the game normally, they display in the wrong order.

- [`0eb2407`](https://github.com/GonzaStd/noClick/commit/0eb240758ba4c822f5ee3d9630e092fd72feedde) Reduced unnecessary coupling

- [`346f1d3`](https://github.com/GonzaStd/noClick/commit/346f1d3591d468aa2236a3d3b3e391bd5f897690) Avoid unnecessary redundancy when providing level to the GameHud.

- [`43829fb`](https://github.com/GonzaStd/noClick/commit/43829fb51b5129331f74fcaa8fbd720ecd6a05db) Consistency on layer names.

- [`74b1709`](https://github.com/GonzaStd/noClick/commit/74b1709f9473d28d4c367fb110d78d501d21aebe) - Moved "hasObjectCloseIn"... from Player to Utilities so it is more general to use and reduces coupling. Also, it now receives Vector2 centers instead of Collidable objects and instead of getting its bounds (except when you want to check first object is between second object limits).

- [`01f463e`](https://github.com/GonzaStd/noClick/commit/01f463e979a36f706cde1141105325094a5ed372) reduced redundancy by automatically configuring each label type with only one "for" loop; and by centralizing data such as style, in enum.

- [`5dd1d56`](https://github.com/GonzaStd/noClick/commit/5dd1d56952ad90375cab0cddb24dcff1b812caa7) use more descriptive name

- [`3d6679f`](https://github.com/GonzaStd/noClick/commit/3d6679f8f3f459dc2ffb78d92e982a4ec28076f8) New way to handle waypoints, avoiding errors as much as possible.

- [`93b3a45`](https://github.com/GonzaStd/noClick/commit/93b3a458154a15150d414a13389c02397bab0806) Method to concatenate steps from all provided entities.

- [`f7b7e87`](https://github.com/GonzaStd/noClick/commit/f7b7e87224aa8fad22197ae94090bc0c8b449610) New way to walk to waypoints, stop in last waypoint and return to spawn.

- [`162aed4`](https://github.com/GonzaStd/noClick/commit/162aed49dd56243dc36b5c0c11f572810d66d9be) Less responsibilities

- [`db28459`](https://github.com/GonzaStd/noClick/commit/db284593d98e39f39fbe6afa34af18e1c299e8bb) Create NPCs in a prolixity way, avoiding as many errors as possible.

Added: npcPath with waypoints to the npcCar.


## Removed:


- [`bcf8934`](https://github.com/GonzaStd/noClick/commit/bcf8934e0f1163973279bf03b7540f8787debaab) Wrongfully imported "Vector" class.


## Renamed:


- [`0ddd7ba`](https://github.com/GonzaStd/noClick/commit/0ddd7ba233d09b87365fc2bf78c50b9859d97d32) - "getPosition()"" methods to "getCurrentPositionCopy()"
- My own "Map" class to "GameMap" as it interferes with "Map" java class
- "Level.handleLevelInput()" to "Level.updateLevel(float delta)" (delta for future use)

- [`66d10d5`](https://github.com/GonzaStd/noClick/commit/66d10d5c0f23538e79de2519dc6e1539abe5aaad) - Missing "Map" to "GameMap"

- [`c2f105f`](https://github.com/GonzaStd/noClick/commit/c2f105f32420dce37f2d54eba1f800582ef9a7e2) - Missing "Map" to "GameMap"

- [`ed29e62`](https://github.com/GonzaStd/noClick/commit/ed29e625ee3f27e4fd7fe90d5a55ed4b30f56cf2) method "genRandomNumber" to "genRandomNumberInClosedInterval" to be more descriptive.


## Updated:


- [`2d4fb97`](https://github.com/GonzaStd/noClick/commit/2d4fb975e942117886103bde82b7b5ee7b4463dc) README files.

- [`c7d4e2d`](https://github.com/GonzaStd/noClick/commit/c7d4e2d10bb85982369f17b8e1585bc185fe5489) README files, with oneliners to try out my game easily.

- [`e0a0743`](https://github.com/GonzaStd/noClick/commit/e0a0743e7dc18778acbb9d0a02b30ee854ef303d) README files, with game logo.

- [`9aff843`](https://github.com/GonzaStd/noClick/commit/9aff8439266cf363caf6cd66e0af820794f23e54) README files with build-from-source clarification

- [`9097f46`](https://github.com/GonzaStd/noClick/commit/9097f4651b9c3534a334ca037e0ce87b6851dcc5) README files with features clarification

## [0.1.0] - 2026-11-19

### Release notes

This prototype is not a finished game. It demonstrates a playable game flow with a menu and game screen, keyboard-controlled movement, spritesheet animation, a Tiled parking-lot environment, camera and viewport handling, and interaction with cars that changes the game state. Visual and audio feedback include plate messages, HUD objective and interaction labels, music, and sound effects, with a mute control. The prototype focuses on the central mechanic and project structure; it does not include every level or final production assets.



## Added:


- [`8460193`](https://github.com/GonzaStd/noClick/commit/84601938b9381c310b9eb7b90cabce7455479e9d) A YouTube gameplay video to the README files using clickable thumbnail previews.

- [`2e012cd`](https://github.com/GonzaStd/noClick/commit/2e012cdf9fba4fe85ffcf22533c65726dcfd0562) A YouTube gameplay video to the README files using clickable thumbnail previews.

## [0.0.25] - 2026-11-19



## Added:


- [`e572474`](https://github.com/GonzaStd/noClick/commit/e5724741b6b9ef2b5ed3f7bfeaf5fb535147f001) Comprehensive changelog with categorized, dated commit history


## Improved:


- [`4dc8998`](https://github.com/GonzaStd/noClick/commit/4dc89980591d99632a8ad3c8b46ee812a99e19d1) do not use scaling with decimals, it looks bad.


## Updated:


- [`ec10b11`](https://github.com/GonzaStd/noClick/commit/ec10b1138966b774d9b2ad7328016d8e804713af) README files to describe the playable prototype

## [0.0.24] - 2026-11-16



## Added:


- [`27a754a`](https://github.com/GonzaStd/noClick/commit/27a754a28c9dfc6c9ae923ad09b5997af3a60472) HUD that shows textLabels dinamically, when they are created and added in Level child class. There are labels for objectives and labels for interactions. Level automatically updates hud labels when Level child adds or removes a label.

- [`b2a55b6`](https://github.com/GonzaStd/noClick/commit/b2a55b63f3fd4a4a75bbc3c483aed6e89e8fc4bf) Implementation of HUD labels. Level1 picks a random car and shows its plate as an objective. When player is near to a car, it shows a message inviting to interact.

## [0.0.23] - 2026-11-15



## Refactored:


- [`bfddbd9`](https://github.com/GonzaStd/noClick/commit/bfddbd98329e0e21048d9ba77f51af2e95374645) shorter lines.

## [0.0.22] - 2026-11-14



## Added:


- [`db852a9`](https://github.com/GonzaStd/noClick/commit/db852a95a78aff5735edbac835afe535abbdf471) method to check if an object is close to the player in the specified radius.


## Fixed:


- [`b0c296d`](https://github.com/GonzaStd/noClick/commit/b0c296dec40ad66ea86d6f643df27bbc610e1638) car starts where the parkingSlotRectangle starts because I changed rectangle size and position in tiled, before this commit.

Improved: instead of "checking collisions" in the parkingSlotRectangle, now the player checks if it is close to the center of the car, in the X axis.


## Improved:


- [`7c1eace`](https://github.com/GonzaStd/noClick/commit/7c1eace7407622641f0008d4d62061e0472744b0) changed name from "is" to "has" to be more descriptive and readable.

Added: method to check if an object is close only in one axis.


## Removed:


- [`264fcf5`](https://github.com/GonzaStd/noClick/commit/264fcf5fec0bde6fed027fff1137f81404111b5f) unused parentheses

## [0.0.21] - 2026-11-12



## Added:


- [`11f29e7`](https://github.com/GonzaStd/noClick/commit/11f29e74301c1adb438d7a6b32ea936727061928) background music. You are able to toggle mute with "m" key.


## Improved:


- [`69065ad`](https://github.com/GonzaStd/noClick/commit/69065ade845ce07b2ced9508aa5b4c76f11f6721) automatically pause music when window is hidden.

- [`fe1b904`](https://github.com/GonzaStd/noClick/commit/fe1b9040822c4577c8e954f29cf29b3e20f4a58f) each level can have its own music.

- [`dd42bf8`](https://github.com/GonzaStd/noClick/commit/dd42bf8e226a2084ac76ca434b73347152f92c66) renamed "cars" map object layer to "parkingSlots" as it is more accurate. I also manually changed the "level-one.tmx" file so each object and layer has a more reasonable id number.

- [`d06ec6c`](https://github.com/GonzaStd/noClick/commit/d06ec6c56549c9a474037a26e9d35629de188b5e) - Renamed "cars" map object layer to "parkingSlots" as it is more accurate.
- Changed (manually) the "level-one.tmx" file so each object and layer has a more reasonable id number.
- Changed (with Tiled) the size and X position of the parkingSlots to match the real slot, were the car should be. No more offsets to draw cars, no more interacting by detecting parking slot overlapping.

## [0.0.20] - 2026-11-12



## Added:


- [`19a0991`](https://github.com/GonzaStd/noClick/commit/19a0991051520693e97b3d748a42e0f7364df0dc) method to get the answer of this problem: n ∈ [min, max] ? (returns true or false)

- [`d8e67b7`](https://github.com/GonzaStd/noClick/commit/d8e67b7ca0a9013d492e7cc8d99dc0a8a17b1277) MenuScreen. Now the game has the ability to start a level by its number, to continue with the last level (saving game progress not implemented yet) and to get back to menu (when pressing ESCAPE key). There are some buttons as placeholders, without logic yet.

- [`f3b9edd`](https://github.com/GonzaStd/noClick/commit/f3b9edde27b0977550d8e9d95afabe43b5b2f675) Enums to "easily" access some Ui textures.

- [`91bbbbc`](https://github.com/GonzaStd/noClick/commit/91bbbbc22160396a24ef7897064407d1a623d72b) Symbol object to be able to draw some ui symbols

- [`ba68714`](https://github.com/GonzaStd/noClick/commit/ba68714f113c55af43bba04f88530490c5b9e5f4) Implementation of "Symbol". Now, every time you see a plate, it leaves a trail of eyes, so you know which plate you just seen.

- [`b3ced9a`](https://github.com/GonzaStd/noClick/commit/b3ced9ad2920d45a0c7ad94f34b569ab39990b90) pop sound when you see a plate.


## Improved:


- [`fcc77b0`](https://github.com/GonzaStd/noClick/commit/fcc77b0acc4a4f53a7d4db1d2805e510da4b9097) "Timerizable" interface is now a father abstract class. Because childs ARE in fact Timerizable, do not "implement" or "contain" a Timerizable. This is more efficient and coherent.

- [`b6adcc1`](https://github.com/GonzaStd/noClick/commit/b6adcc1b04d7dd9d1c8731f1d1010035514a47b4) All drawables must have position and provide position (with vector.cpy())


## Refactored:


- [`0cb9c82`](https://github.com/GonzaStd/noClick/commit/0cb9c82a44969bf92f235f1c7d3e4095dc6f1ee5) Renamed "real" to "box" because it is more accurate, its value is used to set the bounds size. Use more descriptive names like "TILE_SIZE_IN_PIXELS", "horizontalSpritesheetSpacing", etc.

Specially in Level1.initializeLevel() is much cleaner. "parkingSlot" is more descriptive than "object". Some variables were declared only for better readability. Plates generation was cleaned of spaces and its comment was compressed.

Deleted unnecessary variables and comment.

## [0.0.19] - 2026-10-27



## Changed:


- [`4d8d209`](https://github.com/GonzaStd/noClick/commit/4d8d20991372c724b86ee3cdc625a0cef3623006) CustomScaling to avoid conflicts with different resolutions.


## Refactored:


- [`8388fa2`](https://github.com/GonzaStd/noClick/commit/8388fa233f786bf762100d705c0db517269328e1) more descriptive names

- [`cf7480a`](https://github.com/GonzaStd/noClick/commit/cf7480a3bddc2e930581e7c6c27a2629f0870f8b) more descriptive and accurate names for virtual width (after scaled, there's a new virtual width)


## Removed:


- [`2584587`](https://github.com/GonzaStd/noClick/commit/2584587b985e17c7851b91b1978954173599e757) bad usage of viewport screen size.

Added: declaration and implementation of StaticCar.makePlateMessage() being compliant with the single responsibility principle.

Modified: Text() class
 Now textScale is mandatorily specified at constructor.
 Now background logic is better handled: you create a background while building your message, and so you establish its properties. Background is drown (not created), when message is drown.
 Now projection matrix for drawing background and font uses the original virtual size, so it is consistent with different scaling (and it doesn't have to know what scale is using or if it is using Scaling)
 Now position centering is better readable and works better.

## [0.0.18] - 2026-10-25



## Added:


- [`852ef95`](https://github.com/GonzaStd/noClick/commit/852ef95f4974542901ba6937e9324d1b2fdedfda) TODOs for later improvement.


## Fixed:


- [`d7bb526`](https://github.com/GonzaStd/noClick/commit/d7bb526b3f3580d38b86eb2f6ce4a07e21bcd416) now position and size of text is fixed always in the same place, thanks to setting screenProjection matrix to the scaled virtual size.

Improved: positioning with screen viewport size instead of Gdx.graphics calculated size.


## Improved:


- [`efb2e2f`](https://github.com/GonzaStd/noClick/commit/efb2e2fb8f03efdd69413e8d03b2223c54e690cf) Encapsulation by: Instantiating, handling input and drawing of player inside Level.java father class; handling camera position with the player position, inside Level class, etc.

- [`40d5c79`](https://github.com/GonzaStd/noClick/commit/40d5c79d503441fe0c5375f1421419f411715c34) Now you can add a Drawable that is not collidable (for example a text).

- [`00bb83e`](https://github.com/GonzaStd/noClick/commit/00bb83ec3b35ebc7faf4ed9265ac0414b4d67382) make virtual size and screen size accessible for later positioning of objects.

- [`487e3ef`](https://github.com/GonzaStd/noClick/commit/487e3ef216e7c94b8af1046a542ef1dba03a1987) accessibility of static final values.


## Refactored:


- [`ad5461a`](https://github.com/GonzaStd/noClick/commit/ad5461a40460154a505cbfbdb1229f5eb314e317) better encapsulation and application of the single responsibility principle; for objects (types, and objects itself), redistributed depending on how general they are: if they are relative to a level of my game, they go in the level package, if it can be used in any game they go somewhere in the objects package.

- [`0a8b065`](https://github.com/GonzaStd/noClick/commit/0a8b0652ca2bcc4affc9644f7f60dbfebcdf418c) now text is independent of temporization. Texts can be temporary or not. There is exception handling to avoid incorrect implementation of temporization. Now temporaries update is more efficient and readable.

- [`2b0ed42`](https://github.com/GonzaStd/noClick/commit/2b0ed42ced3e4343e4587567693c3cf956862a7c) changed bad spelling name "collisionable" to "collidable".

- [`279880e`](https://github.com/GonzaStd/noClick/commit/279880e69d803b2c377b92a9d27cf719f545b737) changed names to avoid redundancy.

- [`a580553`](https://github.com/GonzaStd/noClick/commit/a580553fa581e4769a5d1171e8380eb7d0b9365b) free font from memory.

- [`6902e5b`](https://github.com/GonzaStd/noClick/commit/6902e5bd874e05d9ff67b6436b8a0548d280eeff) Temporaries were receiving Gdx.graphics.getDeltaTime(). Now they are receiving the supplied delta so timers follow the update input and are easier to test.

- [`67a15a7`](https://github.com/GonzaStd/noClick/commit/67a15a783841be2c175c6f30c2d63ca8a78bdb93) Collidable.getPosition() returned the internal mutable object. A caller could change position without updating collision bounds. Now it returns a copy.

- [`bbcfe35`](https://github.com/GonzaStd/noClick/commit/bbcfe3510883f44ac938c85fbf2fb424d78a151f) Utilities.genRandomDigits() was formatting with fixed %03d (always 3 digits, this was a mistake), so the parameter wouldn’t reliably define the output length. Now the output length is parsed depending on the numberOfDigits parameter.

- [`85c46b8`](https://github.com/GonzaStd/noClick/commit/85c46b830a40451ba01143707007217e1ca3164c) Text.draw() was creating a camera to use its ProjectionMatrix for the background (that's made with ShapeRenderer). As ShapeRenderer is a separate drawing system, the batch has to end before drawing the shape and then begin again for drawing the font.

## [0.0.17] - 2026-10-24



## Fixed:


- [`51b3531`](https://github.com/GonzaStd/noClick/commit/51b35315e002c1556e8e9652884324442ae94899) visual artifacts (vertical and horizontal black lines when moving). Camera is now using integer coordinates of the world.

- [`3e52ac6`](https://github.com/GonzaStd/noClick/commit/3e52ac6448ca86e022969e837707cb3af3ab3a0b) Temporaries were making the player flicker while being deleted. This was happening because "update" logic was running inside Level.render() instead of Level.update(). So now, Level children will have "updateLevel()" method to be overwritten, so Level can have its own update logic in addition to child's one.

- [`450ba37`](https://github.com/GonzaStd/noClick/commit/450ba37b81ea8c6efdbe31baf04f15a11a116236) Now the visual artifacts are really gone.


## Improved:


- [`8f44923`](https://github.com/GonzaStd/noClick/commit/8f44923f069ef1711b602ae6e3b266fcd6956fbe) Fix size to 960x960 (2 the double of the size of the map)

- [`7d552e1`](https://github.com/GonzaStd/noClick/commit/7d552e182eababef11726eeaf1e23b792dcf53d5) Now the game is shown two times its size.

Fixed: Now the player moves normally, smoothly while it doesn't show black bars (as instead of using FitViewport I'm using ScalingViewport) thanks to libGDX wiki, in the page about viewports I was able to fix it easily.


## Removed:


- [`49327c4`](https://github.com/GonzaStd/noClick/commit/49327c4537bf080cad9ba5c57a791e9bc8a8d4a4) Old code in Level.resize() that handled the viewport manually. It was unnecessary.

- [`0601272`](https://github.com/GonzaStd/noClick/commit/0601272e6ca142294f1c62d35712d06e80a60f48) unused properties and method.

- [`397aff7`](https://github.com/GonzaStd/noClick/commit/397aff7b110f5e56b25d36937d7def3e979b8a97) Unused method


## Other:


- [`eed5d95`](https://github.com/GonzaStd/noClick/commit/eed5d95d828e5f4f42e325985997e0230eb0004d) Bad fix: it worked only in windowed mode. In full screen it was so much worst.

## [0.0.16] - 2026-10-22



## Added:


- [`53708f5`](https://github.com/GonzaStd/noClick/commit/53708f507727b7b02b77dcd4791c0976d6d3a616) Implementation of Disposable, Implementation and declaration of Simple Drawable; both for future use.

- [`43d4281`](https://github.com/GonzaStd/noClick/commit/43d42816114bf44f102f567165a1bc3fbbab4ac4) Declaration of "Message" class and "Temporary" class.

Message class asks for text, time to be displayed and font (BitmapFont) of the text. To draw, position must be set, either by using setPosition() or centerPosition(). Optionally, a background can be drawn, with a specified color and padding, text can have another color.

Temporary class has been made to handle temporary drawables, so they are shown for a specified amount of time and then be disposed and deleted from the Array containing them.

- [`f62bcc6`](https://github.com/GonzaStd/noClick/commit/f62bcc6ad45ec10ef11c4d0131acdec63a31651c) Viewport for showing screen accordingly.

- [`8ddfe8b`](https://github.com/GonzaStd/noClick/commit/8ddfe8b27ddc74f2da8cf63f3bb39a66a03d62db) Implementation of message (for showing plates), use of SimpleDrawable for handling diferent types of drawables efficiently, use of "Temporary" class for handling temporary drawables accordingly, disposing them and deleting them from the drawables array when they finish existing; declaration of method for disposing arrays, like drawables array.

- [`be38f7b`](https://github.com/GonzaStd/noClick/commit/be38f7b27b7699e17488faeee32b2c893265e001) getters for better manual positioning.


## Changed:


- [`935e976`](https://github.com/GonzaStd/noClick/commit/935e976e89f3214c0684e85a1240822cd654416a) Instead of searching for a "child of BasicDrawable" we are searching for "any BasicDrawable".

- [`7c7ce1f`](https://github.com/GonzaStd/noClick/commit/7c7ce1f139a8ca67f92d25519470e2220451e314) gradle wrapper properties to look out for the latest version.


## Deleted:


- [`ddde45f`](https://github.com/GonzaStd/noClick/commit/ddde45f6ca49d724956df04b8b762169ba10e81d) debug println.

- [`e31f4f0`](https://github.com/GonzaStd/noClick/commit/e31f4f0c9abafea4e243d5d8fdafad9749c5928b) unnecessary import


## Fixed:


- [`3e6ce63`](https://github.com/GonzaStd/noClick/commit/3e6ce632da4587d3fabde80afa32d358fce29363) Plate should be always OK because now, with help of string formatting, genRandomDigits adds zeros if number is lower than 100, and it returns the String.


## Improved:


- [`d4d0407`](https://github.com/GonzaStd/noClick/commit/d4d040773e6865955d4640c8063ffd1d614074d2) Consistent use of "this"

- [`4833574`](https://github.com/GonzaStd/noClick/commit/483357431ce6ea68ec6ce3e2cfabfaa4ec0d726c) Check if plate is ok

- [`4d9c31b`](https://github.com/GonzaStd/noClick/commit/4d9c31b0bec679f4502956c4661b8c34ef14ffdc) plate text size and positioning.

- [`4e221c1`](https://github.com/GonzaStd/noClick/commit/4e221c16abc9a56dfb4c478f216cf188fe9df8a8) consistent use of "this".

## [0.0.15] - 2026-09-28



## Added:


- [`f9793d1`](https://github.com/GonzaStd/noClick/commit/f9793d1024978ac42ab1eed1e19e3be8cf1bd153) comment explaining that this sentence is only for debugging. And it is double commented so it stops working indefinitely.

- [`ead54d6`](https://github.com/GonzaStd/noClick/commit/ead54d68818b526d35e4d23b5652130b8d5df48f) Utilities class for generating one random letter and X number of digits.

- [`11a8836`](https://github.com/GonzaStd/noClick/commit/11a8836f3adec0047b926aa15e13a8be95e56dec) implementation of Utilities class in genPlate method declaration. It generates only one plate, three letters, three numbers.

- [`f46d5bd`](https://github.com/GonzaStd/noClick/commit/f46d5bda811b3a12f415e96eec6d8e23f0bacc77) "plate" property to StaticCar class, and getPlate method.

- [`2adab65`](https://github.com/GonzaStd/noClick/commit/2adab653cbe26dd9e8d0b9104b77e352b2927f86) implementation of getPlate() method, usage of Set and HashSet to avoid collisions and birth problem, implementation of StaticCar with the new plate parameter.

Finished handling creation of plates.

- [`b773155`](https://github.com/GonzaStd/noClick/commit/b773155a4dcfb4fcac60c8085a387483b6446490) parkingSlotId property and getter for StaticCar to correlate StaticCar instance with rectangleMapObject of the car.

- [`b4762c5`](https://github.com/GonzaStd/noClick/commit/b4762c57bfec1748ead6847781b8576d04e30ad7) handling the view of car plates by just pressing key "E" and correlating parkingSlotId of StaticCar with rectMapObject "id" property. It is shown in the console with println.

Finished basic handling of the view of car plates.


## Changed:


- [`f1d9b1d`](https://github.com/GonzaStd/noClick/commit/f1d9b1deec99286c70c7eeccf7459b460797f7ab) Implementation of StaticCar, now it also has a parkingSlotId parameter.


## Improved:


- [`c596f11`](https://github.com/GonzaStd/noClick/commit/c596f11a6f84e652f0a94ecaaf4e434fbff257a0) Playability, now the player can walk between vehicles.

- [`636a4b3`](https://github.com/GonzaStd/noClick/commit/636a4b3ed33c7f46be51c60ad1af910d15a8b662) map bounds are limited to the parking. Player can't go to the park

## [0.0.14] - 2026-09-26



## Added:


- [`df56ff1`](https://github.com/GonzaStd/noClick/commit/df56ff1f74350716052fa5a6eab5564dd10fff3a) support to update any movable entity (not needed yet, I don't know if I will but seems like a good practice). Instead of updating only the player, it updates all movable entities.

- [`f9e5630`](https://github.com/GonzaStd/noClick/commit/f9e5630388387a49ba1b70b65fb46882cd21a00e) bounds offset for BasicDrawable (so bounds are exactly delimiting the REAL SIZE of the object and not the TILE SIZE with invisible spaces) AND drawBounds for debugging bounds.

- [`b106a20`](https://github.com/GonzaStd/noClick/commit/b106a204447ca1870bd6fbf6143e1dcdafa39f59) REAL SIZE for objects (excluding invisible spaces of sprite size)

- [`0882056`](https://github.com/GonzaStd/noClick/commit/0882056191aa48abfb8fe7fdf882cca9b19126dd) REAL SIZE for movable objects (excluding invisible spaces of sprite size), bounds implementation and collision implementation:
* Block normally when overlapping an object, block inversely when "not overlapping" the map (this is because player SHOULD be inside the map, it means it SHOULD be overlapping).

- [`252a6a3`](https://github.com/GonzaStd/noClick/commit/252a6a30612fe00a1b22c30ad5bc6a6b13ba8ba7) drawing debugging bounds.

- [`48a2a89`](https://github.com/GonzaStd/noClick/commit/48a2a89850802c42363ad5956cba3137687fa00d) Declaration and implementation of DrawableMap.


## Improved:


- [`72d6cc3`](https://github.com/GonzaStd/noClick/commit/72d6cc387d1728dfaba0b7594c6eec7b3a8c72bd) Encapsulation (bounds from protected to private because it shouldn't be shared across children), changed bounds and position to final because this child properties will only need one instance, it won't change to another instance.

- [`20b5f6d`](https://github.com/GonzaStd/noClick/commit/20b5f6d70f6932f6c585be01ba1d83a4014cdd65) Readability.


## Removed:


- [`93ecee0`](https://github.com/GonzaStd/noClick/commit/93ecee03e16244a59bff00486836656dbf4d3f74) Old implementation of bounds in StaticCar. Now it is in BasicDrawable.

## [0.0.13] - 2026-09-22



## Changed:


- [`ab90346`](https://github.com/GonzaStd/noClick/commit/ab903462bda6a2e0b0ac2513136b770235953582) bounds should be responsibility for a father class because there are multiple objects that will need them.


## Other:


- [`a58fc7e`](https://github.com/GonzaStd/noClick/commit/a58fc7e94e29cde59e74d56567a1a07054af5335) WIP

## [0.0.12] - 2026-09-11



## Fixed:


- [`ffc8f0e`](https://github.com/GonzaStd/noClick/commit/ffc8f0e19a57611a8b218b3af9ea4fd0f1bcc48d) Player coordinates were literally the traveled distance. Now the new player position is well calculated and more readable. newPosition = currentPosition + traveledDistance.

- [`0d4d99d`](https://github.com/GonzaStd/noClick/commit/0d4d99d0dd81a826581cef3301665844c05a94f5) Player image wasn't showing because texture region expects "int" and "float" was given. Now it is showing.


## Improved:


- [`ac81024`](https://github.com/GonzaStd/noClick/commit/ac810243c9a6f867074d3110b208007f7afac4f5) Consistent use of methods and attributes qualified with "this."

- [`a91e68c`](https://github.com/GonzaStd/noClick/commit/a91e68c60aa8d3579fd9d75e6b957cfb75436c28) Better separation of responsibilities.

## [0.0.11] - 2026-09-04



## Added:


- [`e81fe1d`](https://github.com/GonzaStd/noClick/commit/e81fe1d56e4b0cb97918dba885589c30178cebdc) bounds initialization.
Changed: sprite width and height to constants with its corresponding nomenclature.

- [`d9b486c`](https://github.com/GonzaStd/noClick/commit/d9b486c68250b4af6734b9e18b6177b537d36b47) Use of StaticEntity.
Improved: Consistency.


## Changed:


- [`8432785`](https://github.com/GonzaStd/noClick/commit/84327851d32814cc563b26caa0f4ba7dd45e412d) From interface to abstract (father) class. Every basic drawable has position and bounds. Removed "dispose" implementation to avoid unnecessary coupling.

- [`ead8d0c`](https://github.com/GonzaStd/noClick/commit/ead8d0ca353753e283a6947a879dc7edfebd7646) extends new BasicDrawable class instead of implementing Disposable. Adapted to match with father class operation. Added "this" word to be consistent and clear about what the code is doing.

- [`ab59e87`](https://github.com/GonzaStd/noClick/commit/ab59e87bb1aa2e06a8e01bbc9f96d50a89e13855) Removed BasicDrawable implementation.

- [`510eed1`](https://github.com/GonzaStd/noClick/commit/510eed1c94eca527dce94ac91544a38963887ffd) Only Player (<MovableEntity>) has the responsibility and knows the sprite width and height (as it is needed and basic for a drawable it is initialized in the BasicDrawable father class), spacing, frames per move and move frame duration.
Improved: Consistent use of "this" word to be clear.
Added: Difference between stride and spacing direction.

- [`d009b2a`](https://github.com/GonzaStd/noClick/commit/d009b2a0e46a4c8d205ef967e2025dd9e952f0e2) width and height to final.


## Fixed:


- [`c3e3dc1`](https://github.com/GonzaStd/noClick/commit/c3e3dc1f8b463ac621c7c7d4f3415c859a46fc49) wrong use of "final".

- [`753a08a`](https://github.com/GonzaStd/noClick/commit/753a08a1bf3203b2b9803afba97b60b9cd182244) Java naming consistency

Renamed non-constant SCREAMING_SNAKE_CASE identifiers to lowerCamelCase in the drawable and movable entity classes to match Java naming conventions.

Co-authored-by: Copilot <223556219+Copilot@users.noreply.github.com>

- [`770c398`](https://github.com/GonzaStd/noClick/commit/770c398ba4e3a3079596b48aa5d5efa85d5f9852) position wrongfully accessed and incorrect getPosition() method in MovableEntity

- [`98300ca`](https://github.com/GonzaStd/noClick/commit/98300cab7fb293722ba5437c92dfb2089d8d612f) using position instead of getPosition(). Now it uses the proper method.


## Improved:


- [`735996c`](https://github.com/GonzaStd/noClick/commit/735996cc4e791cfc604cea172afa62a4717af380) Readability and consistent use of breaklines.

- [`cc2ef2d`](https://github.com/GonzaStd/noClick/commit/cc2ef2d42e3b852353e494b61cff2b85a2efd927) Automatically change bound when position is set.

- [`f887898`](https://github.com/GonzaStd/noClick/commit/f88789800a68425b357fd7c12887205f166cc9ad) Now setPosition is correctly used and isolated.

## [0.0.10] - 2026-09-03



## Improved:


- [`fe48b22`](https://github.com/GonzaStd/noClick/commit/fe48b226d0382348ec2be4970bc63316e8e0d43b) readability of super call.

## [0.0.9] - 2026-09-01



## Added:


- [`dc4cf3a`](https://github.com/GonzaStd/noClick/commit/dc4cf3afdcc156f957ce0326b113ad61d856600d) Utility class to storage constants.

- [`b6ffb72`](https://github.com/GonzaStd/noClick/commit/b6ffb7218df1447b486b9c736c784220c27a249c) Player fixed in the middle of the virtual viewport.

- [`12c8b71`](https://github.com/GonzaStd/noClick/commit/12c8b717956d1eb9f4099a5cbd524d93d269353a) MovableEntity class that animates a spritesheet given, only to move in 4 directions and draw idle like the first column of each row. Lets you specify tile size, spacing, frames per move and move frame duration. It actually moves. It allows to dispose the texture. MovableState and MovableDirection are required.


## Changed:


- [`7cbeec3`](https://github.com/GonzaStd/noClick/commit/7cbeec36f5f555059a9c0d23972f3b1f0f6467e9) "Drawable" to "BasicDrawable" because libGDX has its own "Drawable" interface.

- [`45d497d`](https://github.com/GonzaStd/noClick/commit/45d497d7aeee279937c3df90215235d529542bde) virtual width and height changed from "private" to "protected" so it can be accessible from "Level" children.


## Fixed:


- [`a3c8bb5`](https://github.com/GonzaStd/noClick/commit/a3c8bb5b520653e43e1c75c0178255e5814426ba) Cars were drawn wrong because of rectangle car map object margin. Now they are drawn in the right place.


## Improved:


- [`408d6c1`](https://github.com/GonzaStd/noClick/commit/408d6c1baace7f0a1b6c9773d9783b9b1939f94c) Readability.

- [`d82cc27`](https://github.com/GonzaStd/noClick/commit/d82cc277e0d29953c03fd233b07a0ae4d08588ba) body of the car can change color, but its details remain the same. Now the cars look better.

- [`29d7451`](https://github.com/GonzaStd/noClick/commit/29d74510410c5b502dfb59ba4aca9459951aa777) Added DARK GRAY and LIGHT GRAY colors to cars. White car doesn't look right so I deleted it.

- [`8631f2f`](https://github.com/GonzaStd/noClick/commit/8631f2f1596d1a8366f2aae93590cd3cb1979262) body and details sprites.

- [`b34e597`](https://github.com/GonzaStd/noClick/commit/b34e5977ada7f20cc9fce1824314350d4bf0342d) Now the car is painted with a copy of the color.

- [`36801fd`](https://github.com/GonzaStd/noClick/commit/36801fd9b9e0e36d43e8a6e44fbcc4fb267e16e2) Now the virtual width and height are fixed, and so the viewport completes the void with black.

- [`0aac64f`](https://github.com/GonzaStd/noClick/commit/0aac64f4cb4b577b69929ad8652bf34dc0185636) Now the father class "Level" handles the resize method and camera doesn't need to be set here anymore. Each specific level has to choose where's the position of the camera.

- [`a671cf1`](https://github.com/GonzaStd/noClick/commit/a671cf1420a95ec40362ad54796effbe0d0d755d) Fixed warnings, unused imports, cars may be final, Explicit type replaced with <>.

- [`f00a1b2`](https://github.com/GonzaStd/noClick/commit/f00a1b22454303da6927be1ad1e2202a0fee5510) Fixed some warnings, drawables may be final, Explicit type replaced with <>.

- [`ccfac73`](https://github.com/GonzaStd/noClick/commit/ccfac738bd44ee9e0802c6c93c79efc7f201b937) Player now can move with WASD at a given speed with help of MovableEntity as father. Level1 implements this new player.

## [0.0.8] - 2026-08-31



## Added:


- [`17356ac`](https://github.com/GonzaStd/noClick/commit/17356ac8a1d8b405ef9036e144cb6eb7fc727a91) Facing attribute from Tiled to the Java project.

- [`662a10c`](https://github.com/GonzaStd/noClick/commit/662a10c803715d33502dbcc37f02edf5b5f77b86) A class to draw one car with the following fixed specifications: position, facing and color. It exposes bounds, a method to draw and a method to dispose.

- [`d8cbfa9`](https://github.com/GonzaStd/noClick/commit/d8cbfa971f048d518cb95c64543421d3bdb5fa3b) "Drawable" interface.

- [`af1564c`](https://github.com/GonzaStd/noClick/commit/af1564c4f3d960667060a0b7494fd48a0175bf68) Drawable interface to dispose and draw in the Abstract Level class any drawable.

- [`a2ac033`](https://github.com/GonzaStd/noClick/commit/a2ac033c1323a0e195e1978c76d48a3a1c8542bd) - Abstract Level class: Handles map, drawables, render, dispose, etc.
- Level 1 class: Generates different cars with different colors. Initializes textures.
- Level Factory: handles different levels to be chosen by the user in the future.


## Changed:


- [`3841770`](https://github.com/GonzaStd/noClick/commit/3841770f3ed7866998495a5f95b395fcb8566b3b) level-one pattern sets to match with its real path.


## Improved:


- [`80c6229`](https://github.com/GonzaStd/noClick/commit/80c6229fd0aefbe01403c61199afde9a33e37257) Get enum object from string (because tiled objects return strings).


## Removed:


- [`96c1a57`](https://github.com/GonzaStd/noClick/commit/96c1a57376b88d3e3cb4fa5c4dace212314a9340) car_left.png is redundant and no longer needed.


## Other:


- [`b268760`](https://github.com/GonzaStd/noClick/commit/b268760fbb372ef7edcf636163140f0aba92e5af) Implemented:
- GameScreen: Works with any level, game logic is never treated here, good encapsulation by using Level class.
- NoClickGame: runs gamescreen with the only level that exists by the moment.

## [0.0.7] - 2026-08-28



## Added:


- [`9b69ee0`](https://github.com/GonzaStd/noClick/commit/9b69ee00e114f4a2c0e6f29322676d3ca8c777a2) New assets

- [`ef4fdf7`](https://github.com/GonzaStd/noClick/commit/ef4fdf73798a9917f2d05c9708d0cb3209b50499) New assets

- [`a5b42b1`](https://github.com/GonzaStd/noClick/commit/a5b42b17eaf17fc03b86094395f11d62c7560eec) Map and car layer initialization with facing attribute.


## Removed:


- [`f9139e7`](https://github.com/GonzaStd/noClick/commit/f9139e796fcd03b843f0ff802f091bb99c7b89b8) Bad approach.

## [0.0.6] - 2026-08-28



## Changed:


- [`060a4ee`](https://github.com/GonzaStd/noClick/commit/060a4eebb3b8a72bb04f3a07950e71a3be34b613) level-one to old because it would conflict with another version (sorry for this weird commit).

## [0.0.5] - 2026-08-24



## Added:


- [`856564f`](https://github.com/GonzaStd/noClick/commit/856564f696108b7784cf87318f5a5296107bace2) sprites.


## Removed:


- [`ff90b09`](https://github.com/GonzaStd/noClick/commit/ff90b09e7ab6b1f0751ca4b8ced4dc8b002d04a4) Old car layer.

## [0.0.4] - 2026-08-24



## Added:


- [`3fb7ecf`](https://github.com/GonzaStd/noClick/commit/3fb7ecf6dc3c0326a0dec71752fc908536c5d06b) NoClickGame class and GameScreen class initialization.

- [`62a3d7c`](https://github.com/GonzaStd/noClick/commit/62a3d7ca449a882d4856113a35e2da2ee783a5ab) level one map with car object layer. With an enum attribute called facing.


## Changed:


- [`1365776`](https://github.com/GonzaStd/noClick/commit/13657768b08434dbd2c17e530fdc37111c9e779b) background color, window title, text, button text and its functionality; for learning purposes.


## Removed:


- [`d3e413e`](https://github.com/GonzaStd/noClick/commit/d3e413ef9a4acca0b411dba5c963bdc3f732bcb2) Main.java because it is no longer needed. The new "Main" class is "NoClickGame".
Changed: "Main" to "NoClickGame"

## [0.0.3] - 2026-07-16



## Changed:


- [`3040e5d`](https://github.com/GonzaStd/noClick/commit/3040e5d48de2b4a5742339293d9a589ac8905bca) license to PolyForm Noncommercial License 1.0.0

Updated license information and removed Creative Commons icons.


## Updated:


- [`db15b35`](https://github.com/GonzaStd/noClick/commit/db15b35c5bd72859127a5c83638b046fdf8990b1) license from Creative Commons to PolyForm

Replaced Creative Commons Attribution-NonCommercial-ShareAlike 4.0 International License with PolyForm Noncommercial License 1.0.0, updating terms and conditions for use, distribution, and modifications.

- [`bbbaf40`](https://github.com/GonzaStd/noClick/commit/bbbaf4036a3d4e01cf1a6c97d03c90c0fef36b84) CHANGELOG

- [`d21bb0b`](https://github.com/GonzaStd/noClick/commit/d21bb0b561e02410ce0e52d7b961a5e4f9e778f3) license information in README_en.md

## [0.0.2] - 2026-07-14



## Added:


- [`1e7ef3d`](https://github.com/GonzaStd/noClick/commit/1e7ef3dd9926e307c2f2724e23dd2190fa1cbf6a) project images


## Removed:


- [`b081812`](https://github.com/GonzaStd/noClick/commit/b081812db85d76c659c2cfc768c24e2e18144a8d) old README

- [`ae0ca5b`](https://github.com/GonzaStd/noClick/commit/ae0ca5b63c2af1621fc8ea53d33776887bec2919) old README


## Other:


- [`8b55ff7`](https://github.com/GonzaStd/noClick/commit/8b55ff730396d8a8747aec8637576d3bfb03a125) Revise README for noClick project details

Updated project name and installation instructions in README.

- [`2bd7812`](https://github.com/GonzaStd/noClick/commit/2bd7812a1952f71976b43ec2b6c9efff25704659) Revise README for clarity and consistency

Updated README to improve clarity and consistency in language, including changes to game description and instructions.

- [`7ac331c`](https://github.com/GonzaStd/noClick/commit/7ac331c111ca88bc4537765a26dc9b36e908b563) Release version 0.1.0 and update CHANGELOG

Updated the changelog to reflect the first release version and added details about project files and configurations.

## [0.0.1] - 2026-07-11



## Fixed:


- [`90a8bef`](https://github.com/GonzaStd/noClick/commit/90a8befd3c2e54f98879023182baf5d096898310) Really url to purposal wiki.

- [`fbe461b`](https://github.com/GonzaStd/noClick/commit/fbe461b7791143ac278eac149a9d570c54a493da) Note.

- [`8220f81`](https://github.com/GonzaStd/noClick/commit/8220f8143169e6ee3dd521b68194882a3497bb3b) Note.


## Other:


- [`dc17071`](https://github.com/GonzaStd/noClick/commit/dc17071c0f8863b2dc9439609c7170a72eff7834) It contains initial repository configurations (name, developer, description, main technologies, wiki url, basic compile and execution instructions).

- [`852eef0`](https://github.com/GonzaStd/noClick/commit/852eef02f4f178271036ae724634a9806193d076) It contains the "Attribution-NonCommercial-ShareAlike 4.0 International" license in plain text.

- [`cdf1fdf`](https://github.com/GonzaStd/noClick/commit/cdf1fdf1045d170c331b271bf3d463a98535755d) Project initialized with gdx-liftoff utility

## [0.0.0] - 2026-07-11



## Added:


- [`1425d2b`](https://github.com/GonzaStd/noClick/commit/1425d2b3315a4864e7fff979bc5217f20ec7fc74) CHANGELOG by the first time with future additions

[unreleased]: https://github.com/GonzaStd/noClick/compare/v0.1.0..HEAD
[0.1.0]: https://github.com/GonzaStd/noClick/compare/v0.0.25..v0.1.0
[0.0.25]: https://github.com/GonzaStd/noClick/compare/v0.0.24..v0.0.25
[0.0.24]: https://github.com/GonzaStd/noClick/compare/v0.0.23..v0.0.24
[0.0.23]: https://github.com/GonzaStd/noClick/compare/v0.0.22..v0.0.23
[0.0.22]: https://github.com/GonzaStd/noClick/compare/v0.0.21..v0.0.22
[0.0.21]: https://github.com/GonzaStd/noClick/compare/v0.0.20..v0.0.21
[0.0.20]: https://github.com/GonzaStd/noClick/compare/v0.0.19..v0.0.20
[0.0.19]: https://github.com/GonzaStd/noClick/compare/v0.0.18..v0.0.19
[0.0.18]: https://github.com/GonzaStd/noClick/compare/v0.0.17..v0.0.18
[0.0.17]: https://github.com/GonzaStd/noClick/compare/v0.0.16..v0.0.17
[0.0.16]: https://github.com/GonzaStd/noClick/compare/v0.0.15..v0.0.16
[0.0.15]: https://github.com/GonzaStd/noClick/compare/v0.0.14..v0.0.15
[0.0.14]: https://github.com/GonzaStd/noClick/compare/v0.0.13..v0.0.14
[0.0.13]: https://github.com/GonzaStd/noClick/compare/v0.0.12..v0.0.13
[0.0.12]: https://github.com/GonzaStd/noClick/compare/v0.0.11..v0.0.12
[0.0.11]: https://github.com/GonzaStd/noClick/compare/v0.0.10..v0.0.11
[0.0.10]: https://github.com/GonzaStd/noClick/compare/v0.0.9..v0.0.10
[0.0.9]: https://github.com/GonzaStd/noClick/compare/v0.0.8..v0.0.9
[0.0.8]: https://github.com/GonzaStd/noClick/compare/v0.0.7..v0.0.8
[0.0.7]: https://github.com/GonzaStd/noClick/compare/v0.0.6..v0.0.7
[0.0.6]: https://github.com/GonzaStd/noClick/compare/v0.0.5..v0.0.6
[0.0.5]: https://github.com/GonzaStd/noClick/compare/v0.0.4..v0.0.5
[0.0.4]: https://github.com/GonzaStd/noClick/compare/v0.0.3..v0.0.4
[0.0.3]: https://github.com/GonzaStd/noClick/compare/v0.0.2..v0.0.3
[0.0.2]: https://github.com/GonzaStd/noClick/compare/v0.0.1..v0.0.2
[0.0.1]: https://github.com/GonzaStd/noClick/compare/v0.0.0..v0.0.1
[0.0.0]: https://github.com/GonzaStd/noClick/tree/v0.0.0

