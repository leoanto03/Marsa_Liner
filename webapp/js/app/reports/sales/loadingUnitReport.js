app.controller('loadingUnitReportCtrl', function(
        $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,$timeout, $window,$localStorage) {
    
    $scope.resetData=function(){
        $scope.quotation = {  
        		vessel : [],
        		vesselCode : '',
        		voyage : [],
        		voyageCode : '',
                validFrom : '',
                validTo : ''
            };
            $scope.cleardata('txtvessel');
            $scope.cleardata('txtVoyage');
    };
    
        $scope.quotation = {   
        		vessel : [],
        		vesselCode : '',
        		voyage : [],
        		voyageCode : '',
                validFrom : '',
                validTo : ''
            };
            
            $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
            
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
    }).error(function(datas){
        logger.logError("Error");
    });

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
    
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })


     $http.get('app/pendingBL/getVesselList').success(function(datas) {
        console.log("datas::::::::::::::::::::::::getList::::::::::");
        debugger;
        console.log(datas);
        $scope.vesselList = datas;
        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#txtvessel").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    console.log(element);
                    var vesselCodes = "";
                    if ($scope.quotation.vessel.length > 0) {
                        angular.forEach($scope.quotation.vessel, function(item, key) {
                            debugger;
                            if (vesselCodes == "") {
                                vesselCodes = item.vesselCode;
                            } else {
                                vesselCodes += "," + item.vesselCode;
                            }
                            $scope.quotation.vesselCode = vesselCodes;
                        });
                    } else {
                        $scope.voyageList = [];
                        $scope.voyageList = 'Select';
                        $("#txtVoyage").empty();
                        $scope.fetchVoyageListNoData();
                    }
                    $scope.fetchVoyageList(vesselCodes);
                    console.log($scope.quotation.vesselCode);

                }
            });
            $("#txtvessel").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);
    }).error(function(datas) {
    });
    $scope.fetchVoyageListNoData = function() {
        $timeout(function() {
            $("#txtVoyage").multiselect({
                maxHeight : 200,
            });
            $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);

    }
    $scope.fetchVoyageListNoData();
    
    
    $scope.fetchVoyageList = function(vesselCodes) {
        debugger;
        if (vesselCodes != "" && vesselCodes != undefined && vesselCodes != null) {
            var url = 'app/pendingBL/getVoyageList?vesselId=' + vesselCodes;
            $http.get(url).success(function(datas) {

                if (datas.voyageList.length > 0) {
                    $scope.voyageList = datas.voyageList;
                } else {
                    $scope.voyageList = [];
                    $scope.voyageList = 'Select';
                }

                $timeout(function() { // You might need this timeout to be
                    // sure its run after DOM render.
                    $("#txtVoyage").multiselect('destroy');
                    $("#txtVoyage").multiselect({
                        maxHeight : 200,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search',
                        onChange : function(element, checked) {

                            var voyageCodes = "";
                            if ($scope.quotation.voyage.length > 0) {
                                console.log("$scope.pendingblList.voyage:::::::::::::");
                                console.log($scope.quotation.voyage);
                                angular.forEach($scope.quotation.voyage, function(item, key) {
                                    if (voyageCodes == "") {
                                        voyageCodes = item.text;
                                    } else {
                                        voyageCodes += "," + item.text;
                                    }
                                    $scope.quotation.voyageCode = voyageCodes;
                                });
                            } else {
                                $scope.polList = [];
                                $scope.polList = 'Select';
                                $("#txtPol").empty();

                                $scope.podList = [];
                                $scope.podList = 'Select';
                                $("#txtPod").empty();
                                $scope.fetchPolListNoData();
                            }
                            console.log($scope.quotation.voyageCode);

                        }
                    });
                    $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                }, 2, false);
            }).error(function(datas) {
            });
        } else {
            debugger;
            $("#txtVoyage").multiselect('destroy');
            $("#txtVoyage").multiselect({
                maxHeight : 200,
            });
            $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }
    }
        

	$scope.exportData = function() {
		$scope.quotation.filePath = "filePath/LoadingUnitReport.xlsx";
		$scope.quotation.fileName = "LoadingUnitReport.xlsx";

		if ($scope.quotation.vesselCode != null && $scope.quotation.vesselCode != undefined && $scope.quotation.vesselCode != '') {
			var validFrom = document.getElementById('validFrom').value;
			var validTo = document.getElementById('validTo').value;
			var url = 'app/loadingUnitReport/exportConsumptionExcel?vessel=' + $scope.quotation.vesselCode + '&voyage=' + $scope.quotation.voyageCode + '&fromDate=' + validFrom + '&toDate=' + validTo;
			$http.get(url).success(function(data) {
				console.log(data);
				console.log(data.fileName);
				if (data.success == true) {
					logger.logSuccess(data.message);
					$("#loadingUnitXLExport").bind('click', function() {
					});
					$('#loadingUnitXLExport').simulateClick('click');
				} else {
					logger.logError(data.message);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select vessel!");
		}
	};
    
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


});

