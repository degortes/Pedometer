import Foundation

@objc public class arestep: NSObject {
    @objc public func echo(_ value: String) -> String {
        print(value)
        return value
    }
}
