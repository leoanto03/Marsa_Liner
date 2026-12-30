'use strict';


app.controller('transassignvoyageCtrl', function($scope, $rootScope,$stateParams, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window, $state, $controller) {
    var vessel = $stateParams.vessel;
    var voyage = $stateParams.voyage;
    $scope.vessel=vessel;
    $scope.voyage=voyage;
    $http.get('transbooking/request/heading').success(function(data) {   
        $scope.messageHeaderList=data.bookingSummaryHeaderList;
  
    $http.get('transbooking/request/assignbookingdetails?vessel=' + vessel + '&voyage=' + voyage + '').success(function(data) {        
        $scope.summaryReportList = data.lBookingSummary; 
        
        if($scope.summaryReportList == undefined || $scope.summaryReportList.length ==0){
            
            logger.logError("No record found")
            $location.path('booking/transhipmentrequest');  
        }
      
    
    })
   
});
});

    
app.controller('translistCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $window, $state, $controller) {

    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;   
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    
    

   $scope.getList = function() {
        var url = 'transbooking/request/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lTranshipmentBooking)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lTranshipmentBooking);
            }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getList();

  $scope.deleteRow = function(bookingDetailId, index) {
            ngDialog.openConfirm().then(function() {
            var myURL = 'transbooking/request/deleteTranshipmentBooking';
            $http({
                url : myURL,
                data : bookingDetailId,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data.success == true) {
                   
                    logger.logSuccess(data.message);
                } else
                    logger.logError("Error in Delete TranshipmentBooking!");
            }).error(function(data) {
                logger.logError("Error in Delete TranshipmentBooking!");
            });

        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    
    $scope.bookingrequest ={
        vessel:'',
        voyage:''
    }
    $scope.reset=function(){
        $scope.bookingrequest ={
                vessel:'',
                voyage:''
            }
        
        $scope.getList();
    }
    $scope.vesselList =[];
    $scope.voyageList =[];
    /*$http.get('transbooking/request/vessel').success(function(data) {
        $scope.vesselList = data.vesselList;
        
    }).error(function(data) {

    });*/
    var formCode = $('#form_code_id').val();
    $http.post('portCosting/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
  
    });
    $scope.$watch('bookingrequest.vessel', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {         
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            });
          
        } else {
            $scope.bookingrequest.voyage = '';
            
            $scope.voyageList = [];
        }
    });
    $scope.deleteAssignvoyage=function(){
        
        var warringmsg="<li>Please fill the required fields</li>";
        var valid=true;
        if($scope.bookingrequest.vessel == '' || $scope.bookingrequest.vessel == undefined){
            warringmsg =warringmsg+"<li> VESSEL -Field is required</li>";
            valid=false;
            
        }
        if($scope.bookingrequest.voyage == '' || $scope.bookingrequest.voyage == undefined){
            warringmsg =warringmsg+"<li> VOYAGE -Field is required</li>";
            valid=false;
        }
        
        
        if(valid){
            
            $state.go('app.salesmarketing.transhipmentbooking.delete', ({             
                'voyage' : $scope.bookingrequest.voyage ,
                 'vessel' : $scope.bookingrequest.vessel
            }));
            
         
        }else{
            logger.logError(warringmsg);
        }
        
    }
    $scope.search=function(){
        
        var warringmsg="<li>Please fill the required fields</li>";
        var valid=true;
        if($scope.bookingrequest.vessel == '' || $scope.bookingrequest.vessel == undefined){
            warringmsg =warringmsg+"<li> VESSEL -Field is required</li>";
            valid=false;
            
        }
        if($scope.bookingrequest.voyage == '' || $scope.bookingrequest.voyage == undefined){
            warringmsg =warringmsg+"<li> VOYAGE -Field is required</li>";
            valid=false;
        }
        
        
        if(valid){
            
            var url = 'transbooking/request/search?vessel=' + $scope.bookingrequest.vessel + '&voyage=' + $scope.bookingrequest.voyage;
            $scope.rowCollection=[];
            $http.post(url).success(function(data) {
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lTranshipmentBooking)) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lTranshipmentBooking);
                }
                $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError(warringmsg);
        }
    }
  

    //navigate to add page
    $scope.add = function() {
       // $location.path('/booking/transhipmentrequest/add');
        $state.go('app.salesmarketing.transhipmentbooking.add',{}, { reload: true });
        
    };

 
    $scope.viewTransRequest = function(bookingReqId) {
        $location.path('booking/transhipmentrequest/view/' +bookingReqId);        
          
    }
    
    //navigate to edit page
    $scope.edit = function(bookingReqId) {
        
        console.log(bookingReqId);
        $location.path('booking/transhipmentrequest/edit/' + bookingReqId);

    };


    $scope.helpVideo = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'transhipmentBkRequestHelpModal',
            scope : $scope,
            controller : $controller('TranshipmentRequestHelpCtrl', {
                $scope : $scope
            })
        });
    };
    $scope.algorithmView = function(){
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});
app.controller('TranshipmentRequestHelpCtrl', function($scope, $http,ngDialog,logger,$location,$timeout) {
    
    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
