# Prototype
![noClick-prototype](https://twisted.hackclub-assets.com/bd4563db-cbdb-420a-a70d-cdfb88453bcb-119586/noclick-prototype.png)

The game has a working prototype, finished prototype on this commit: https://github.com/GonzaStd/noClick/tree/2e012cdf9fba4fe85ffcf22533c65726dcfd0562

The prototype has the next functionalities and characteristics:
- Code organized to allow scalability (you can make as many levels as you want, with a Object Oriented Programing approach (Level father class that handles what every level should do).
- Only platform available: PC at the moment (has Java uses JVM, any PC Operating System that allows running Java Virtual Machine is okay).
- Music: A little bit of music, toggled on/off with "m" key.
- Sound: A little bit of sound, on this first level when you interact to see car plates.
- First screen: Menu that allows to create a new game (at the moment just this Level1, without persistance) and allows to exit.
- Second screen: The game screen that dinamically shows you and starts the level you are currently on. Handles pauses and resumes of music.
- Hud: It's like a table shown on top of the game, with a little bit of transparency, that displays objectives and interact labels. The labels are handled by each child of "Level" father class.
- TiledMap: One of the first things I did. The map of my first level, a parking lot, where the player will have to do jamming or intercept NPC's car key signal, in order to obtain information that's inside the car. The map has a road on the left, the parking lot on the middle and some trees in the right side.
  ![tiledmap-background](https://twisted.hackclub-assets.com/9984764a-2a66-444c-91f9-d1b0679ab664-261000/tiledmap-background.png)
  Note: Ignore the orange objects on the left side, I added them to environment layer on the next stage, after prototype, but I don't want to delete them yet so I took the picture with them, sorry for this detail.
  ![tiledmap-background-and-environment](https://twisted.hackclub-assets.com/3758d1f1-f7f2-4f2c-9e95-202d75633857-328852/tiledmap-background-and-environment.png)
  ![tiledmap-parking](https://twisted.hackclub-assets.com/01a7e7a6-8bf6-4e07-81cc-8631ea98237b-340160/tiledmap-parking.png)
  ![tiledmap-parkingslots-layer](https://twisted.hackclub-assets.com/efb6c5c3-0edd-49e3-a561-c93b5fbbd005-343683/tiledmap-parkingslots-layer.png)
- Art: All art used at the moment was obtained from opengameart.org which I'm very grateful for.
  ![roguelikeCity](https://twisted.hackclub-assets.com/2c55d0f5-9d7e-4a19-b017-a37e915a572e-57475/roguelikecity.png)
  ![plant_repack_16x16](https://twisted.hackclub-assets.com/b1680c93-7205-4d74-9fea-0ab38de07f5f-37747/plant_repack_16x16.png)
  ![character_base_16x16](https://twisted.hackclub-assets.com/cbe37feb-def6-4df0-b747-3f5ed830273e-712/character_base_16x16.png)
- Cars: The first level has procedurally generated cars, their colors and plates are different for each instance of the game. I had to modify the car asset: separate lights and wheels from the skin of the car, and convert the skin (which had a particular colour) to grayscale, so I can change the car to any colour I want, in the code.
  ![car_right_details](https://twisted.hackclub-assets.com/1ea10851-6d54-4d5e-bbc0-6edaff653b79-475/car_right_details.png)
  ![car_right_body_grayscale](https://twisted.hackclub-assets.com/e0df5080-0e10-47af-9d19-741b78c47569-1695/car_right_body_grayscale.png)
  ![car_right](https://twisted.hackclub-assets.com/a39b6da4-e68c-4b2b-b2c8-26ab22fe69c8-705/car_right.png)
- Objective: One car is randomly selected to be the objective. And this car's plate is shown on a label in the hud.
- Interactions: When you are near to a car (only in X axis) in a determined "radius" of distance, you will see an interaction label inviting you to interact with "e" key to see the car plate. When you press "e", in Level1 (which has the responsibility to understand what you want to do), it makes the plate message and you see a Symbol indicating what's the last car you have seen. This same Level1 class is in charge of showing you the interaction label when you are near, by using the "findInteractableCar" method of itself, method that imlements a method declared in Player class.
  ![context_icons](https://twisted.hackclub-assets.com/7d1e97c3-a73a-45ae-a166-2e81090b6f9d-1022/context_icons.png)

That is, more or less, in summary, what I've done for this first prototype, labeled in changelog as version 0.2.0.

Note on ai: AI was used (and will always be used) for assistance (answering coding questions and I sometimes implemented a little bit of code it suggested that allowed me to advance somewhere I got stuck, very few times). I used it for CHANGELOG.md, as it did a summary of my commit messages that have been done ENTIRELY AND MANUALLY BY ME.
