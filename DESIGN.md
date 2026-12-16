# Design explanation

**Why is this topic personal or humorous to you?**
I like talking about politics, and I decided to make a political party generator to talk about them
**What does each class represent and why does the primary class contain an object of the second class?**
the Primary Class represents the general party, while Status represents the party Status.
In order to check the status of any given Party found in Class one, it needs to use a secondary instance of the Status Class.
This is mainly done for organization sake rather than anything
**What defaults does your no-argument constructor use, and why?**
I just randomly picked the German SPD and their 2025 results as their baseline; as it's just an example of a mainstream political party. 
**What is the purpose of your third constructor? Which arguments does it accept?**
It's a simplized parameterized constructor that accepts Name, Ideology, and Region. And It's Purpose is to initalize a newly created object so it stars in a ready state.
mainly for the benefit of the user. 
**How do you ensure the creation counter increases exactly once per object?**
by establishing the counter as a private int in the initalizer before only having the ++; in each of the constructors. 
**What does your tester demonstrate?**
It demonstrates that my code works. More specifically, it checks that the code accurately generates a party and it's status correctly;
along with the corresponding counter tied to the PoliticalParty class and it's Instances. 
