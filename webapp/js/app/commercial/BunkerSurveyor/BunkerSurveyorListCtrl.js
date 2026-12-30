/**
 * 
 *//**
 * 
 */'use strict';
app.controller('BunkerSurveyorListCtrl', function($scope, $rootScope, $http, sharedProperties, $location, logger, $log, ngDialog, $state, $modal, utilsService, $window) {
    $scope.showExcel = true;
    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.rowCollectionBunkerRate  = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.requestType = 'reqPO';

    $scope.add = function() {
        $state.go('app.commercial.bunkerSurveyor.add');
    };

    $scope.getList = function() {

        var url = 'app/bunkerSurveyor/list'
        $http.get(url).success(function(data) {
            console.log("data.objPortMaster");
            console.log(data.objPortMaster);
            if (data.success == true) {
                console.log(data);
                $scope.rowCollection = data.dataList;
               
               
            }
        });
    };

    $scope.getList();
    
    
    $scope.getListFromBunkerRate = function() {
		var url = 'app/bunkerSurveyor/listfromBunkerRate'
        $http.get(url).success(function(data) {
            console.log("data.objPortMaster");
            console.log(data.objPortMaster);
            if (data.success == true) {
                console.log(data);
                $scope.rowCollectionBunkerRate = data.dataList;
               
               
            }
        });
    };
    $scope.getListFromBunkerRate();
    /** ********Add,Edit and Delete******** */

    $scope.tenderCalendar = {
        tenderCalendarId : '',
        tenderContract : '',
        customer : '',
        startDate : '',
        endDate : '',
        revalidDate : '',
        contactPerson : '',
        emailAddress : '',
        remarks : '',
        isEdit : false

    }

    $scope.downloadNewFile = function(id,path,filename) {
        $window.open(path+"/"+filename, 'MARSALINER', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }

  // remove to the real data holder
	$scope.deleteRow = function(bunkerCode, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/bunkerSurveyor/delete';
			$http({
				url: myURL,
				data: bunkerCode,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data.success == true) {
					logger.logSuccess(" Deleted Successfully");
					$scope.getList();
					$scope.getListFromBunkerRate();
				} else if (data.message != '') {
					logger.logError(data.message);
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
			}).error(function(data) {
				logger.logError("Error in Delete Port Master!");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});

    };   


    $scope.excel = function(){
       var url = 'app/bunkerSurveyor/exportBunkerValues';
        $http.get(url).success(function(data) {
           if (data.success ) {
               $("#BRExport").bind('click', function() {
               });
               $('#BRExport').simulateClick('click');
               logger.logSuccess("Exported successfully!");
           }else{
               logger.logError("Error Please Try Again");
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
   }
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }

    // Redirecting Page

    $scope.EditRow = function(bunkerCode, index) {
        $location.path('/bunkerSurveyor/edit/' + bunkerCode);
    };

    $scope.EditReqRow = function(bunkerCode, index) {
        $location.path('/bunkerSurveyor/editfromRateReq/' + bunkerCode);
    };

    $scope.view = function(bunkerCode, index) {
        $location.path('/bunkerSurveyor/view/' + bunkerCode);
    };
    
    $scope.viewReq = function(bunkerCode, index) {
        $location.path('/bunkerSurveyor/view/' + bunkerCode);
    };
    
    
    $scope.sendMail= function(obj){
        if(obj.porefNo != undefined && obj.porefNo != ''){
            $http.post('app/bunkerSurveyor/sendMailToBunkerSurveyor?bunkerConfRefNo='+obj.porefNo).success(function(response) {
               if(response.success){
                   logger.logSuccess('Mail Sent Successfully..!');
               }else{
                   logger.logError('Unable to Send Mail...!');
               }
            });
        }else{
            logger.logError('Please select bunker Confirm No');
        }
    }
    
    
  // remove to the real data holder
	$scope.deleteReqRow = function(bunkerCode, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/bunkerSurveyor/deleteRateReq';
			$http({
				url: myURL,
				data: bunkerCode,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data.success == true) {
					logger.logSuccess(" Deleted Successfully");
					$scope.getListFromBunkerRate();
				} else if (data.message != '') {
					logger.logError(data.message);
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist");
				}
			}).error(function(data) {
				logger.logError("Error in Delete Port Master!");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});

    };  

});

