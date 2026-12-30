angular.module('app').config([ '$stateProvider', '$urlRouterProvider', function($stateProvider, $urlRouterProvider) {

    $stateProvider.state('app.finance.controlscreen', {
        abstract : true,
        data : {
            title : 'Finance Control Screen'
        }
    })
       .state('app.finance.controlscreen.tariff', {
        abstract : true,
        data : {
            title : 'Tariff'
        }
    })
     .state('app.finance.controlscreen.tariff.agencytariff', {
        abstract : true,
        data : {
            title : 'Agency Tariff'
        }
    })
    
    .state('app.finance.controlscreen.tariff.agencytariff.list', {
        url : '/controlscreen/tariff/agencytariff/list',
        data : {
            title : 'List'
        },
        views : {
            "content@app" : {
                controller : 'agencyTariffCtrl',
                templateUrl : 'views/finance/controlscreen/tariff/agencyTariffList',
                resolve : {
                    deps : [ '$ocLazyLoad', function($ocLazyLoad) {
                        return $ocLazyLoad.load([ 'js/app/finance/controlscreen/tariff/agencyTariffCtrl.js' ]);
                    } ]
                }
            }
        }
    })

} ]);