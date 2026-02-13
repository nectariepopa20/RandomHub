RandomHub
=========

BungeeCord Proxy plugin brings you the posibility to balance the load of players between multiple hub servers, using Random.

Build (BungeeCord 1.21)
-----------------------
- Requires BungeeCord 1.21 API (tested with 1.21-R0.4).
- Compile: `mvn clean package`
- Output: `target/RandomHub.jar`

If you see `NoSuchMethodError: net.md_5.bungee.chat.TextComponentSerializer: method 'void <init>()' not found` when running on BungeeCord 1.21, that comes from code still using the old chat API. Use `ComponentSerializer.deserialize(json)` or `ComponentSerializer.parse(json)` instead of `new TextComponentSerializer()`.
