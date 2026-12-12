impl Solution {
    pub fn max_product(nums: Vec<i32>) -> i64 {
        let mut first: i64 = 0;
        let mut second: i64 = 0;

        for num in nums {
            let value = (num as i64).abs();

            if value >= first {
                second = first;
                first = value;
            } else if value > second {
                second = value;
            }
        }

        first * second * 100_000
    }
}
