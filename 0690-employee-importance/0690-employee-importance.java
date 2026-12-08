/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution {
    public int getVal(int id, Map<Integer, Employee> map) {
        Employee e = map.get(id);
        int val = e.importance;

        if(e.subordinates == null) {
            return val;
        }

        for(int i: e.subordinates) {
            val += getVal(i, map);
        }

        return val;
    }
    public int getImportance(List<Employee> emp, int id) {
        Map<Integer, Employee> map = new HashMap<>();

        for(Employee e: emp) {
            map.put(e.id, e);
        }

        return getVal(id, map);
    }
}