'use strict';
angular.module('app').directive('validDecimal', function() {

    return {
        require : '?ngModel',
        link : function(scope, element, attrs, ngModelCtrl) {
            if (!ngModelCtrl) {
                return;
            }

            ngModelCtrl.$parsers.push(function(val) {

                if (isNaN(val) || ((index_dot = String(val).indexOf('.')) != -1 && String(val).length - index_dot > 3)) {
                    var clean = val.replace(/(\s+)?.$/, '');
                    if (val !== clean) {
                        ngModelCtrl.$setViewValue(clean);
                        ngModelCtrl.$render();
                    }
                    return clean;
                }
                var clean = val.replace(/[^0-9.]+/g, '');
                if (val !== clean) {
                    ngModelCtrl.$setViewValue(clean);
                    ngModelCtrl.$render();
                }
                return clean;
            });
            element.bind('keypress', function(event) {
                if (event.keyCode === 32) {
                    event.preventDefault();
                }
            });
        }
    }
});
