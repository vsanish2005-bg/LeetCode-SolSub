use std::collections::HashMap;

impl Solution {
    pub fn valid_arrangement(pairs: Vec<Vec<i32>>) -> Vec<Vec<i32>> {
        let mut graph: HashMap<i32, Vec<i32>> = HashMap::new();
        let mut degree: HashMap<i32, i32> = HashMap::new();

        for pair in &pairs {
            let from = pair[0];
            let to = pair[1];

            graph.entry(from).or_default().push(to);
            *degree.entry(from).or_insert(0) += 1;
            *degree.entry(to).or_insert(0) -= 1;
        }

        // Start at the vertex with out-degree = in-degree + 1.
        // If the graph is an Eulerian circuit, use any edge's source.
        let mut start = pairs[0][0];
        for (&node, &difference) in &degree {
            if difference == 1 {
                start = node;
                break;
            }
        }

        // Iterative Hierholzer's algorithm.
        let mut stack = vec![start];
        let mut reversed_path: Vec<i32> = Vec::with_capacity(pairs.len() + 1);

        while let Some(&node) = stack.last() {
            let next = graph.get_mut(&node).and_then(|edges| edges.pop());

            if let Some(neighbor) = next {
                stack.push(neighbor);
            } else {
                reversed_path.push(stack.pop().unwrap());
            }
        }

        reversed_path.reverse();

        let mut answer = Vec::with_capacity(pairs.len());
        for i in 0..reversed_path.len() - 1 {
            answer.push(vec![reversed_path[i], reversed_path[i + 1]]);
        }

        answer
    }
}