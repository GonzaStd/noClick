# Current status of my project
![noClick-current-status-3-dec-2026](https://twisted.hackclub-assets.com/49614a82-0e3f-46eb-997e-de4989bdfffc-119181/noclick-current-status-3-dec-2026.png)
![noClick-current-status-3-dec-2026_2](https://twisted.hackclub-assets.com/a2fa0477-d59a-41c0-8e38-5ebf65eca22f-111468/noclick-current-status-3-dec-2026_2.png)

This is after version 0.2.0 but is still a protoype. Since that version, I added:
- On TiledMap: Waypoints for NPC spawn and movement, hiding spots and collisionables layer (that are not yet in use), collisionable polygons for: cars and bases of trees; "hide" polygons for tree leaves, etc. I also added some object on the road for hiding, maybe I'll change them later because I don't like very much how they look like.
  ![tiledmap-hidingspots-layer](https://twisted.hackclub-assets.com/a8f78b48-6fca-45a1-b36e-10fc185f60d9-346376/tiledmap-hidingspots-layer.png)
  ![tiledmap-collisionables-layer](https://twisted.hackclub-assets.com/e9e6c965-9941-499a-854b-c09a6bf3386e-365751/tiledmap-collisionables-layer.png)
  ![tiledmap-waypoints](https://twisted.hackclub-assets.com/ceefd0ca-6dbc-49b8-9e75-959876b4a01d-413540/tiledmap-waypoints.png)
- Made some improvements on: redundancy, coupling, minor design problems, refactoring code, etc. Also added methods and code useful for walking with waypoints.
- Now there is a CarKey, NPCs that walk to their cars (that are assigned depending on the NPCs region, one of the cars is the objective car), and the NPC actions the key when it's doing its routine. There is a timer, displayed on the HUD, that shows the time when the NPCs will arrive (start their routines).
- Minor fixes: NPCs were not disposing right and were getting assign a car in the wrong region of the parking lot.
