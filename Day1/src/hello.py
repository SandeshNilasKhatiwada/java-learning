class Student:
    def __init__(self, name):
        self.name = name

    def getter(self):
        print("Name is", self.name)


s = Student("Sandesh")
s.getter()
