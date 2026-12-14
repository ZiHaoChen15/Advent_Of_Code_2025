import re

INPUT_FILE = "large_input_day1_2025.txt"

with open(INPUT_FILE) as file:
  lines = [line.strip() for line in file if line.strip()]

value = 50
value_list = []
password = 0

for direction in lines:
  numbers = re.findall(r"\d+", direction)
  if not numbers:
    continue
  step_value = int(numbers[0])

  if direction[0] == "L":
    value = (value - step_value) % 100
    value_list.append(value)
  elif direction[0] == "R":
    value = (value + step_value) % 100
    value_list.append(value)

for x in value_list:
  if x == 0:
    password = password + 1

print(password)
