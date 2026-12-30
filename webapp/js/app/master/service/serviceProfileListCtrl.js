
'use strict';
app.controller('serviceProfileListCtrl', function(sharedProperties, $window, $scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $state) {

	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.sectorList = [];
	$scope.vesselList = [];
	
	 $scope.hideUploadIcon=true;

	$scope.serviceMasterData = {
		sectorCode : '',
		sectorName : '',

		operationSince : '',
		eqmtCntrlEnable : '',
		isActive : '',
		commenceDate : '',
		completionDate : '',
		companyCode : '',
		companyLocation : '',
		tables : []

	};

	$scope.getTranslationListUtil = function(limit, offset) {
		var url = 'app/serviceProfile/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
				console.log(data);
				$scope.dataLoopCount++;
			} else {
				if ($scope.dataLoopCount == 0) {
					$scope.showEmptyLabel = true;
				}
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.lServiceMasterBean)) {			
			if ($scope.dataLoopCount == 0) {
				$scope.showEmptyLabel = true;
			}
		} else {
			$scope.rowCollection = $scope.rowCollection.concat(data.lServiceMasterBean);

		}
	};

	$scope.getTranslationList = function() {
		$scope.dataLoopCount = 0;
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		$scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
	};

	$scope.getTranslationList();

	 $scope.add = function(){
		 $state.go('app.master.service.serviceprofile-add');
	 };
	 
	/** ********Add,Edit and Delete******** */

	 // remove to the real data holder
    $scope.deleteRow = function(sectorCode, index) {
        ngDialog.openConfirm().then(function() {
			var myURL = 'app/serviceProfile/delete';
			$http({
				url : myURL,
				data : sectorCode,
				method : 'post',
				dataType : 'json',
				headers : {
					'Accept' : 'application/json',
					'Content-Type' : 'application/json'
				}
			}).success(function(data) {
				if (data == true) {
					$scope.displayedCollection.splice(index, 1);
					logger.logSuccess("Service Profile Deleted Successfully");
				} else
					logger.logError("You Can't Delete this Record, Related Data Exist!");
			}).error(function(data) {
				logger.logSuccess("Error in Delete Service Profile!");
			});
		}, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };
    

	// Redirecting Page For Edit  Functionality

	$scope.editRow = function(sectorCode) {
	    $location.url('/service/serviceprofile/edit?sectorCode='+sectorCode);

	}
	
	 $scope.view = function(sectorCode ) {
	       
	       
	     $location.url('/service/serviceprofile/view?sectorCode='+sectorCode);
	       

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
	 
	
     $scope.getExcelExport = function(){
         var d = new Date();
         var n = d.getMinutes();
         var s = d.getSeconds();
         var mon=Number(d.getMonth())+1;
         var day=d.getDate();
         var yr=d.getFullYear();
         var ms=d.getMilliseconds();
         $scope.rsbean = {
                 fileName : ''
         }
         
         $scope.filename="ServiceProfile"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
         
         $scope.rsbean.fileName="ServiceProfile"+day+""+mon+""+yr+""+n+""+s+""+ms;
         
         $http.post('app/serviceProfile/excelexport',$scope.rsbean).success(function(data) {
             if (data.success == true) {
                     $('#exportXl').remove();
                     $('.excel').append('<div id="exportXl"></div>');
                             var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                         
                            $('#exportXl').append(file);
                            $("#tbExcelExport").bind('click', function() {
                            });
                            $('#tbExcelExport').simulateClick('click');
                     
                     
                  /*   $("#freightManifestExcelLink").bind('click', function() {
                     });
                     $('#freightManifestExcelLink').simulateClick('click');
                  */   logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to Export!..");
             }
             
         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });
     }
     
});

