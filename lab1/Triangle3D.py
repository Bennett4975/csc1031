#!/usr/bin/env python3


class Dot3D(object):
    def __init__(self, x, y, z, label=None):
        self.x = x
        self.y = y
        self.z = z
        self.label = label

    def distance_to(self, other):
        return ((other.x - self.x) ** 2 + (other.y - self.y) ** 2 + (other.z - self.z) ** 2) ** 0.5

    def add_vector(self, other):
        return Dot3D(self.x + other.x, self.y + other.y, self.z + other.z, f"{self.label}+{other.label}")

class Triangle3D:
    def __init__(self, dot1, dot2, dot3):
        self.dot1 = dot1
        self.dot2 = dot2
        self.dot3 = dot3

    def calculate_perimeter(self):
        return self.dot1.distance_to(self.dot2) + self.dot1.distance_to(self.dot3) + self.dot2.distance_to(self.dot3)

    def calculate_area(self):
        s = (self.calculate_perimeter()) / 2
        return (s * (s - self.dot1.distance_to(self.dot2)) * (s - self.dot1.distance_to(self.dot3)) * (s - self.dot2.distance_to(self.dot3))) ** 0.5
