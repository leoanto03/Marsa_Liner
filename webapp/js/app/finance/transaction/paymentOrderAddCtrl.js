app.controller('paymentOrderAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state,sharedProperties,$window, $injector,ListService) {
    
    $scope.PaymentOrderMasterData = {
            subGroupAcctCode : '',
            groupHeadCode : '',
            subGrpAcctName : '',
            grpHeadName : '',
                grpHd:''
    };
    
    
    $scope.cancel = function() {
        $location.path("/transaction/paymentorder");
    };
    
    $scope.getDropdownvalue = function() {
        $http.get('app/paymentorder/getSupplier').success(function(datas) {
            
            var grpList=[];
            $scope.FetchingValues(sharedProperties.getObject());
            for(var i=0;i<datas.groupHeadList.length;i++){
                grpList.push({
                    id:datas.groupHeadList[i].groupHeadCode,
                    text:datas.groupHeadList[i].grpHeadName
                });
                $scope.groupHeadList=grpList;                   
            }               
        });
        
        
    }
    $scope.getDropdownvalue();
    
    
    
    
    /****Date Picker*****/
    $scope.datepicker = function() {
        $scope.disabled = function(date, mode) {
            return (mode === 'day' && (date.getDay() === 0 || date.getDay() === 6));
        };

        $scope.dattaxdata.colorseOptions = {
            formatYear : 'yy',
            startingDay : 1
        };

        $scope.formats = [ 'dd/MM/yyyy' ];
        $scope.format = $scope.formats[0];
    }
    $scope.showPaymentOrderDate = function($event,value) {
        $event.preventDefault();
        $event.stopPropagation();

        $scope[value] = true;
    };
    
    $scope.dateOptions = {
            'year-format': "'yy'",
            'starting-day': 1
          };
});

app.service("ListService",function($http,$q){
    
    this.getDateInDDMMYYYY=function convert(str) {
        var date = new Date(str),
            mnth = ("0" + (date.getMonth()+1)).slice(-2),
            day  = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("-");
    }
});