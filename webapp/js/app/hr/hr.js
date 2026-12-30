angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.hr', {
        abstract : true,
        data : {
            title : 'Master'
        }
    })
    
    
} ]);