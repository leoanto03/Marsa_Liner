app.directive('highchart', function () {
    return {
        restrict: 'E',
        template: '<div></div>',
        replace: true,

        link: function (scope, element, attrs) {
          
            scope.$watch(function() { return attrs.chart; }, function() {
          
        
              if(!attrs.chart) return;              
       
              var chart = JSON.parse(attrs.chart);
            
              element.highcharts(chart);
            
            });
        
        }
    }
});