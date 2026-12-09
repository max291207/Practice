(learning1)
abstractClass arrName = {some objects of subclass}

for (abstractClass object : arrName){
    object.method();  
}
-doesnt work if method is not defined inside abstract class
-even if its defined for the object(through an interface)
-object.method here looks at type defined in loop(here, abstract class) which might not inlucde interface methods

(learning2)
-interface methods are automatically made public. (even if not public keyword not mentioned)
-all interface methods need to be overritted with "public" keyword.

