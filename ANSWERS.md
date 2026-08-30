# Part B

1. In Sighting, make the fields private or protected and add getters. Then answer in ANSWERS.md: what did
   `private` buy you that Python's `_sightings` naming convention did not?


    *In Java the access modifiers gave me defensive code where the
    fields are not just protected by naming conventions but are truely
    private to their class.


2. FieldNotebook must compose its list, not inherit it. Then write two sentences on what would go wrong if
   FieldNotebook extends ArrayList<Sighting>. Be specific, name a method that would become available and
   should not be.
    
        *This would diminish the flexibility of the FieldNotebook
        because of inheritance hierarchies, and would not pass the
        "IS-A" test. Many methods such as remove and addAll would be
        available and Sightings could be added and removed unchecked.

3. Add a describeAll() method to FieldNotebook that loops over List<Sighting> calling describe(). One call
   site, three different outputs. In ANSWERS.md, name the mechanism that makes that work and explain where
   the decision is made (compile time or run time?).

        *This happens at compile time because Java types statically
        types during compile. This demonstrates an exmaple of 
        composition and delegation.

4. Add a second implementer of Describable that is not a Sighting — e.g. a WeatherNote. Add it to
   describeAll()'s handling without changing Sighting at all. This is the moment "program to an interface"
   stops being a slogan.

        *We should have programmed to the Describable interface for 
        all things in FieldNotebook. By not doing this we have coupled
        FieldNotebook to Sightings and made it difficult to add the 
        WeatherNote as another Observable. Still trying to understand
        to be honest.
*C4 Reflection

      *While I am still trying to understand all of what we did in C4
      I do believe that with the beginning part we did not gain much.
      From what I understood it was mostly necessary to port the code
      over to Java but I do wonder if Java allows to a different
      implemnetation that can achieve the same output parity.



# Part D

The provided Python, and therefore your Java port, contains at least four design decisions that will not survive
contact with a growing program. Find one. For this one, write:
5. Where it is (class and method)
      

      *The Sighting class is the design decision that I believe will
      not survive contact when the program grows. Specifically the
      getWhen method will not scale when/if more free inputs for dates
      are allowed.


6. What breaks when the program grows: be concrete, invent a plausible new requirement


      *In the busisestSpecies in the NotebookQueries it expects an int
      to add and if it recieves a different input like a String it may
      break, summingInt probably does not know how to deal with it.

7. Your guess at how you would fix it, in plain English, no pattern names required


      *Based on what I learned while following along in the lab videos
      we could try overloading the contructor? Allowing for flexible 
      behavior. Then using streams to filter to int or whatever we 
      decide to use.