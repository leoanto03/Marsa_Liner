'use strict';

angular.module('app').directive('pageSelect', function() {

    return {
        restrict : 'E',
        template : '<input type="number" type="range" min="1" class="ui-pg-input select-page" ng-model="inputPage" ng-change="selectPage(inputPage)">',
        link : function(scope, element, attrs) {
            scope.$watch('currentPage', function(c) {
                scope.inputPage = c;
            });
        }
    }
});
