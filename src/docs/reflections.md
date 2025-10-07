# Reflections

### preproduction

I started by making a miro board and laid out all the game's systems using sticky notes. Once that was done I then made each of the core empty classes before starting on the actual programming.
I should have made the various packages as well to keep a clean file structure and I had to spend a bit of time later refactoring the project. I also should probably have made the entire project a separate repo from my exercise repo but now it would destroy my push history so ill keep it in mind until next time.
### production
The first thing I tackled was the character system first of which was the character class itself, implementing all the basics was pretty straightforward.
When I then started implementing the concrete classes and the monster class I ran into some issue with the attack() function. It took some time to realise that I needed to implement it as an abstract function in character for it to work properly.

The next thing I implemented was the encounter system which was probably the most simple of the systems to implement and most of the work with it later on was in using it as a bridge between different game systems such as giving the player rewards from defeating enemies.

Thirdly I tackled the combat system which was probably what was most worked on and revised. Not surprising since it was probably the most complex part of the game. More on that in the design section. 

In parallel to the combat system I also implemented the weapons and this was fairly straightforward. There was some busywork in getting variable text output when characters attack each-other but nothing too complex. Later I did have to rework the classes a little bit to implement the Purchasable interface but this was pretty painless overall.

The last thing to implement was the shop system and maim menu which was probably the most fun systems to implement and surprisingly straightforward. 

Something I noticed in hindsight while documenting how I worked on the project was that I should have done more pushes and been more descriptive on them to aid in documentation.
### Design
Initially I wanted to make a more complex turn-based combat system which would have included a dodge mechanic and a flee mechanic.
however I decided against it due to time constraints. The system I did implement follows the criteria almost 1-1.

I did however include a bonus damage mechanic to balance the game in favour of the player somewhat. All enemies in the game deal damage purely based on their weapon's base damage and special attacks but the player also gets bonus damage based on their level. This is to ensure the player always has an advantage against the enemy even if they have a slightly higher base damage on their weapon which also allowed me to reuse the enemy weaponry in the shop.

### recursion

I decided to use recursive programming for my menus and the combat system because if felt it would make
programming these simpler and faster for me and avoid debugging loops step by step. 

In hindsight however using while loops would have probably been preferable to avoid extra programming of each case where a loop could end. I spent a decent amount of time debugging problems caused by this.

### interface
Using interfaces allowed me to easily reuse logic for both purchasing weapons and the healing potion in the shop and also implement custom behaviour with the same function call.
It could also potentially have allowed me to put all purchasables in a single list in the shop but I didn't implement it that way.
### Graphics

I included some ascii art generated from paint.net images of enemies and rooms to make the theme of the game stand out. I also think it added a bit of extra charm.

### Conclusion
Overall I'm fairly satisfied with how the project turned out. Some things I would do differently next time would be to nail down the file structure before creating any classes, do more and smaller pushes each time a feature is worked on, prioritize using while loops instead of recursive programming and perhaps have other people playtest to find bugs and issues quicker.