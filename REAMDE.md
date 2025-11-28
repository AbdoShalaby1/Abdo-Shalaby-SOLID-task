I tried my best, although I know it's still not optimal, I would like some guidance

The notification class has fields that not all children will use, we used NULL checking,
which is not the best, also it has a lot of unused getters, noti type with String is also problematic,
it would be better to use inheritance here and make Alert and Promote subclasses,
you have 2 methods to do the same thing "render" but with different channels, it would be better to
have one method but change its implementation or change content based on a parameter,
NotificationManager does multiple things which is bad, the validation is hard coded and we
have if-else ladder which is bad practice and a lot of functionality in a single method

Notification is better to be a parent class then Alert and Promotional inherit from it to not
have unused fields in the base class, each notification's fields are handled in the constructor
so no NULL values will be present, and if we want to access specific data to the subclass, we can
downcast, also unused getters are better removed, another thing is instead of hard coding channels,
it's better to make them interfaces and call the .send() method directly
without checking "abstract the logic", the code should be open for extending and
closed for modifying
