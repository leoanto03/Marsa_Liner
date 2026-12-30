'use strict';

app.factory('SHIFTBOOKING', function($http, $q, logger) {
    var SHIFTBOOKING = new Object();
    SHIFTBOOKING.getSectorList = function(i) {
        var sectorData = $q.defer();
        var sectorList;
        $http.post('invoiceGenerate/listService').success(function(data) {
            sectorList = data.lInvoiceGenarateService;
            sectorData.resolve(sectorList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return sectorData.promise
    }

    SHIFTBOOKING.getVesselList = function(j) {
        var vesselData = $q.defer();
        var vesselList;
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            vesselList = data.vesselList;
            vesselData.resolve(vesselList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return vesselData.promise
    }

    SHIFTBOOKING.getVoyageDefaultList = function(k) {
        var voyageData = $q.defer();
        var voyageList;
        $http.post('invoiceGenerate/listDefaultVoyage').success(function(data) {
            // voyageList = data.lInvoiceGenarateDefaultVoyage;
            voyageData.resolve(voyageList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise

    }

    SHIFTBOOKING.getVoyageList = function(shiftBookingSearchData) {
        var voyageData = $q.defer();
        var voyageList;
        $http.get('app/commonUtility/voyageList?vesselCode='+shiftBookingSearchData.vesselCode).success(function(data) {
            voyageList = data;
            voyageData.resolve(voyageList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise
    }

    SHIFTBOOKING.getpolList = function(shiftBookingSearchData) {
        var polData = $q.defer();
        var polList;
        $http.post('booking/shiftBooking/listPolPod?voyageId=' + shiftBookingSearchData.voyageId).success(function(data) {
            polList = data.lInvoiceGenaratePol;
            polData.resolve(polList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return polData.promise
    }

    SHIFTBOOKING.getpodList = function(shiftBookingSearchData) {
        var podData = $q.defer();
        var podList;
        $http.post('booking/shiftBooking/listPolPod?voyageId=' + shiftBookingSearchData.voyageId).success(function(data) {
            podList = data.lInvoiceGenaratePod;
            podData.resolve(podList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return podData.promise
    }
    SHIFTBOOKING.getfpodList = function(shiftBookingSearchData) {
        var fpodData = $q.defer();
        var fpodList;
		$http.post('app/commonUtility/getPort').success(function(data) {
            fpodList = data.commonUtilityBean;
            fpodData.resolve(fpodList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return fpodData.promise
    }

    SHIFTBOOKING.getslotList = function(shiftBookingSearchData) {
        var slotData = $q.defer();
        var slotList;
        $http.post('booking/shiftBooking/listPolPod?voyageId=' + shiftBookingSearchData.voyageId).success(function(data) {
            slotList = data.lInvoiceGenarateSlot;
            slotData.resolve(slotList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return slotData.promise
    }

    SHIFTBOOKING.getcustomerList = function(shiftBookingSearchData) {
        var customerData = $q.defer();
        var customerList;
        $http.post('booking/shiftBooking/listPolPod?voyageId=' + shiftBookingSearchData.voyageId).success(function(data) {
            customerList = data.lInvoiceGenarateCustomer;
            customerData.resolve(customerList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return customerData.promise
    }

    // Shift To

    SHIFTBOOKING.getVoyageListTo = function(shiftBookingSearchData) {
        var voyageData = $q.defer();
        var voyageList;
        $http.get('app/commonUtility/voyageList?vesselCode='+shiftBookingSearchData.vesselCodeTo).success(function(data) {
            voyageList = data;
            voyageData.resolve(voyageList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise
    }

    SHIFTBOOKING.getpolListTo = function(shiftBookingSearchData) {
        var polData = $q.defer();
        var polList;
        $http.post('booking/shiftBooking/getToPol' , shiftBookingSearchData).success(function(data) {
            polList = data.voyagePortList;
            polData.resolve(polList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return polData.promise
    }

    SHIFTBOOKING.getpodListTo = function(shiftBookingSearchData) {
        var podData = $q.defer();
        var podList;
        $http.post('booking/shiftBooking/getToPod' , shiftBookingSearchData).success(function(data) {
            podList = data.voyagePortList;
            podData.resolve(podList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return podData.promise
    }

    SHIFTBOOKING.getslotListTo = function(shiftBookingSearchData) {
        var slotData = $q.defer();
        var slotList;
        $http.post('booking/shiftBooking/listPolPod?voyageId=' + shiftBookingSearchData.voyageIdTo).success(function(data) {
            slotList = data.lInvoiceGenarateSlot;
            slotData.resolve(slotList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return slotData.promise
    }

    SHIFTBOOKING.getcustomerListTo = function(shiftBookingSearchData) {
        var customerData = $q.defer();
        var customerList;
        $http.post('booking/shiftBooking/listPolPod?voyageId=' + shiftBookingSearchData.voyageIdTo).success(function(data) {
            customerList = data.lInvoiceGenarateCustomer;
            customerData.resolve(customerList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return customerData.promise
    }

    return SHIFTBOOKING;
});

app.controller('shiftBookingCtrl', function($scope, $rootScope, $state, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$filter, SHIFTBOOKING) {

    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 100;
    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    $scope.getList = function() {
        var url = 'booking/shiftBooking/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {

            if (data.success == true && !utilsService.isUndefinedOrNull(data.lBookingRequest)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lBookingRequest);
            }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
    };

    $scope.getSearchList = function(shiftBookingSearchData) {
        debugger;
        $scope.rowCollection = [];
        if (shiftBookingSearchData.voyageId == '') {
            logger.logError("Please select voyage");
        } else {

            var url = 'booking/shiftBooking/viewBookinglist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&voyage=' + shiftBookingSearchData.voyageId + '&pol=' + shiftBookingSearchData.pol + '&pod=' + shiftBookingSearchData.pod+ '&fpod=' + shiftBookingSearchData.fpod+ '&exvoyage=' + shiftBookingSearchData.exvoyage;
            $http.get(url).success(function(data) {

                if (data.success == true && !utilsService.isUndefinedOrNull(data.lBookingRequest)) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.lBookingRequest);
                }
                $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            $scope.offsetCount = $scope.limitCount + $scope.offsetCount;

        }
    };
    $scope.getSearchListonWatch = function(shiftBookingSearchData) {
        $scope.rowCollection = [];
        if (shiftBookingSearchData.voyageId == '') {
            logger.logError("Please select voyage");
        } else {
        var url = 'booking/shiftBooking/viewBookinglist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&voyage=' + shiftBookingSearchData.voyageId + '&pol=' + shiftBookingSearchData.pol + '&pod=' + shiftBookingSearchData.pod+ '&fpod=' + shiftBookingSearchData.fpod+ '&exvoyage=' + shiftBookingSearchData.exvoyage;
        $http.get(url).success(function(data) {

        if (data.success == true && !utilsService.isUndefinedOrNull(data.lBookingRequest)) {
            $scope.rowCollection = $scope.rowCollection.concat(data.lBookingRequest);
        }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
            $scope.offsetCount = $scope.limitCount + $scope.offsetCount;
        }
    };

    $scope.dotShiftBooking = function(objHdr, row) {
        
        var shiftBookingDtl = $filter('filter')($scope.rowCollection, { select:  true });
		var exVoyageDtl = $filter('filter')(shiftBookingDtl, function(item) {
		    return item.exvoyage !== null && item.exvoyage !== '';
		});
		var bookingIds = shiftBookingDtl.map(function(item) {
        	return item.bookingDetailId;
    	}).join(',');

		let podToPort = "";
		if(objHdr.podTo?.split("-")?.length == 2) {
			podToPort = objHdr.podTo.split("-")[0];
		}
		
        console.log("shiftBookingDtl**********8");
        console.log(shiftBookingDtl);
        console.log($scope.shiftBookingSearchData);
        $scope.shiftBookingSearchData.shiftBookingDetails=shiftBookingDtl;
        $scope.shiftBookingSearchData.bookingDetailID=bookingIds;
        if (objHdr.voyageIdTo == '') {
            logger.logError("Please select Shift to voyage");
        } else if (objHdr.polTo == '') {
            logger.logError("Please select Shift to Pol");
        } else if (objHdr.podTo == '') {
            logger.logError("Please select Shift to Pod");
        } else if (objHdr.fpod == '') {
			logger.logError("Please Select Shift From FPOD");
		} else if (objHdr.fpodTo == '') {
			logger.logError("Please Select Shift to FPOD");
		} else if(exVoyageDtl.length > 0 && (objHdr.fpod != objHdr.fpodTo || podToPort != objHdr.fpodTo)) {
			logger.logError("Cannot change FPOD of Bookings with Exvoyage");
			return;
		}  
        else {
            var toPolArr=objHdr.polTo.split("-");
            var toPodArr=objHdr.podTo.split("-");
           // alert(toPolArr[1]);
           // alert(toPodArr[1]);
            if(parseInt(toPolArr[1])<parseInt(toPodArr[1])){
            $scope.rows = row;
            var voyageIdTo = objHdr.voyageIdTo;
            var vesselCodeTo = objHdr.vesselCodeTo;
            var polTo = objHdr.polTo;
            var podTo = objHdr.podTo;
            var fpodTo = objHdr.fpodTo;
            var sectorTo = "";
            var i;
            var j = 0;
            var jsonString = [];
            var len = $scope.rows.length;

            for (i = 0; i < len; i++) {
                if ($scope.rows[i].select) {
                    var bookDtlId = $scope.rows[i].bookingDetailId;
                    var bookingReqId = $scope.rows[i].bookingRequestNo;
                    var exvoyage = $scope.rows[i].exvoyage;
                    var remarks = $scope.rows[i].remarks;

                    jsonString.push({
                        "bookingDetailId" : bookDtlId,
                        "bookingReqId" : bookingReqId,
                        "vesselCodeTo":vesselCodeTo,
                        "voyageIdTo" : voyageIdTo,
                        "polTo" : polTo,
                        "podTo" : podTo,
                        "fpodTo" : fpodTo,
                        "exvoyage" : exvoyage,
                        "sectorTo" : sectorTo,
                        "remarks" : remarks
                    });

                    j = j + 1;

                }
            }
            if (j <= len && j != 0) {
             /*   $http({
                    method : "post",
                    url : "/booking/shiftBooking/doShift",
                    data : $scope.shiftBookingSearchData
                }).success(function(result) {
                    if(result.success){
                    logger.logSuccess("Bookings shifted Successfully");
                    $location.path("/booking/shiftBooking");
                    $state.reload(); 
                    }else{
                        if(result.duplicateBookReqList!=null && result.duplicateBookReqList.length>0){
                            logger.logError("Bookings not shifted! <BR>The following bookings are duplicate: "+result.duplicateBookReqList);
                        }else{
                            logger.logError("Bookings not shifted!");
                        }
                    }
                });*/
                $http.post('booking/shiftBooking/checkProformaExist' , $scope.shiftBookingSearchData).success(function(resultProfo) {
                    if(resultProfo.success){
                $http.post('booking/shiftBooking/checkArrDptExist' , $scope.shiftBookingSearchData).success(function(result) {
                    if(result.success){
                    }else{
                        if(result.message!=null && result.message != '' && result.message != undefined){
                            alert(result.message +"  Please contact Support if any port sequence mismatch in Arr/Dept Report!!!!!");
                            $http.post('booking/shiftBooking/doShiftwoArrDpt' , $scope.shiftBookingSearchData).success(function(result) {
                                if(result.success){
                                    logger.logSuccess("Bookings shifted Successfully");
									if(result.message1?.length == 0) {
										logger.logError(result.message1);
									}
                                    $location.path("/booking/shiftBooking");
                                    $state.reload(); 
                                    }else{
                                        if(result.duplicateBookReqList!=null && result.duplicateBookReqList.length>0){
                                            logger.logError("Bookings not shifted! <BR>The following bookings are duplicate: "+result.duplicateBookReqList);
                                        }else{
                                            logger.logError(result.message);
                                        }
                                    }
                            });
                        }
                    }
                });
                    }else{
            $scope.proformaDetailList = resultProfo.proformaDetailList || [];

            // Show the modal
            $('#proformaModal').modal('show');
	
					}
                });
            } else {
                logger.logError("Please select the record!");
            }

        }else{
            logger.logError("Please select POL seq less than POD Seq");
        }
    }
    };
    
    $scope.proceedWithShift = function() {
    	$('#proformaModal').modal('hide');
                $http.post('booking/shiftBooking/checkArrDptExist' , $scope.shiftBookingSearchData).success(function(result) {
                    if(result.success){
                    }else{
                        if(result.message!=null && result.message != '' && result.message != undefined){
                            alert(result.message +"  Please contact Support if any port sequence mismatch in Arr/Dept Report!!!!!");
                            $http.post('booking/shiftBooking/doShiftwoArrDpt' , $scope.shiftBookingSearchData).success(function(result) {
                                if(result.success){
                                    logger.logSuccess("Bookings shifted Successfully");
									if(result.message1?.length == 0) {
										logger.logError(result.message1);
									}
                                    $location.path("/booking/shiftBooking");
                                    $state.reload(); 
                                    }else{
                                        if(result.duplicateBookReqList!=null && result.duplicateBookReqList.length>0){
                                            logger.logError("Bookings not shifted! <BR>The following bookings are duplicate: "+result.duplicateBookReqList);
                                        }else{
                                            logger.logError(result.message);
                                        }
                                    }
                            });
                        }
                    }
                });
	};

    $scope.multiSelect = function(obj) {

        angular.forEach(obj, function(row, index) {
            if (row.select) {
                row.select = false;
            } else {
                row.select = true;
            }
        });

    };

    // Header
    $scope.shiftBookingSearchData = {
        sectorCode : '',
        sectorName : '',
        vesselCode : '',
        vesselName : '',
        voyageId : '',
        pol : '',
        pod : '',
        fpod:'',
        slot : '',
        customer : '',
		exvoyage : '',

        sectorCodeTo : '',
        sectorNameTo : '',
        vesselCodeTo : '',
        vesselNameTo : '',
        voyageIdTo : '',
        polTo : '',
        podTo : '',
        fpodTo:'',
        slotTo : '',
        customerTo : '',
        shiftBookingDetails:[]

    };

    $scope.sectorList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.exvoyageList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.slotList = [];
    $scope.customerList = [];

    $scope.sectorListTo = [];
    $scope.vesselListTo = [];
    $scope.voyageListTo = [];
    $scope.polListTo = [];
    $scope.podListTo = [];
    $scope.slotListTo = [];
    $scope.customerListTo = [];

    $scope.tempList = SHIFTBOOKING.getSectorList();

    $scope.tempList.then(function(data) {
        $scope.sectorList = data;
    });

    $scope.tempList1 = SHIFTBOOKING.getVesselList();

    $scope.tempList1.then(function(data) {
        $scope.vesselList = data;
    });

    $scope.tempList2 = SHIFTBOOKING.getVoyageDefaultList();

    $scope.tempList2.then(function(data) {
        $scope.voyageList = data;
    });
	
    $http.get('app/commonUtility/getVoyageList').success(function(datas) {
		$scope.exvoyageList = datas;
        }).error(function(datas) {
    });

    $scope.reset=function(){
        $scope.shiftBookingSearchData = {
                sectorCode : '',
                sectorName : '',
                vesselCode : '',
                vesselName : '',
                voyageId : '',
                pol : '',
                pod : '',
                fpod : '',
                slot : '',
                customer : '',
				exvoyage : '',

                sectorCodeTo : '',
                sectorNameTo : '',
                vesselCodeTo : '',
                vesselNameTo : '',
                voyageIdTo : '',
                polTo : '',
                podTo : '',
                fpodTo : '',
                slotTo : '',
                customerTo : '',
               shiftBookingDetails:[]
            };
    }
    
    $scope.$watch('shiftBookingSearchData.vesselCode', function(newValue, oldValue) {

        $scope.shiftBookingSearchData.voyageId = '';
        $scope.shiftBookingSearchData.pol = '';
        $scope.shiftBookingSearchData.pod = '';
        $scope.shiftBookingSearchData.fpod = '';
        $scope.shiftBookingSearchData.slot = '';
        $scope.shiftBookingSearchData.customer = '';
        $scope.shiftBookingSearchData.exvoyage = '';

        $scope.voyageList = [];
        $scope.polList = [];
        $scope.podList = [];
        $scope.slotList = [];
        $scope.customerList = [];

        if (newValue != '') {
            $scope.getVoyageList();
        }
    });

    $scope.$watch('shiftBookingSearchData.vesselCodeTo', function(newValue, oldValue) {

        $scope.shiftBookingSearchData.voyageIdTo = ''
        $scope.shiftBookingSearchData.polTo = ''
        $scope.shiftBookingSearchData.podTo = ''
        $scope.shiftBookingSearchData.slotTo = ''
        $scope.shiftBookingSearchData.customerTo = ''
        $scope.shiftBookingSearchData.exvoyage = '';

        $scope.voyageListTo = [];
        $scope.polListTo = [];
        $scope.podListTo = [];
        $scope.slotListTo = [];
        $scope.customerListTo = [];

        if (newValue != '') {
            $scope.getVoyageListTo();
        }
    });

    $scope.getVoyageList = function() {
        $scope.tempList = SHIFTBOOKING.getVoyageList($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.voyageList = data;
        });

    };

    $scope.getVoyageListTo = function() {
        $scope.tempList = SHIFTBOOKING.getVoyageListTo($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.voyageListTo = data;
        });

    };

    $scope.$watch('shiftBookingSearchData.voyageId', function(newValue, oldValue) {

        $scope.shiftBookingSearchData.pol = '';
        $scope.shiftBookingSearchData.pod = '';
        $scope.shiftBookingSearchData.fpod = ''
        $scope.shiftBookingSearchData.slot = '';
        $scope.shiftBookingSearchData.customer = '';
        $scope.shiftBookingSearchData.exvoyage = '';

        $scope.polList = [];
        $scope.podList = [];
        $scope.slotList = [];
        $scope.customerList = [];

        if (newValue != '') {
            // $scope.getOnchangeVesselList();
            $scope.getpolList();
            $scope.getpodList();
            $scope.getfpodList();
            $scope.getslotList();
            $scope.getcustomerList();
         //   $scope.getActivityList($scope.shiftBookingSearchData.voyageId);

        }
    });

    $scope.$watch('shiftBookingSearchData.voyageIdTo', function(newValue, oldValue) {

        $scope.shiftBookingSearchData.polTo = ''
        $scope.shiftBookingSearchData.podTo = ''
        $scope.shiftBookingSearchData.slotTo = ''
        $scope.shiftBookingSearchData.customerTo = ''
        $scope.shiftBookingSearchData.exvoyage = '';

        $scope.polListTo = [];
        $scope.podListTo = [];
        $scope.slotListTo = [];
        $scope.customerListTo = [];

        if (newValue != '') {
            // $scope.getOnchangeVesselList();
            $scope.getpolListTo();
            $scope.getpodListTo();
            $scope.getslotListTo();
            $scope.getcustomerListTo();
        //    $scope.getActivityListTo($scope.shiftBookingSearchData.voyageIdTo);

        }
    });
    $scope.$watch('shiftBookingSearchData.pol', function(newValue, oldValue) {
        $scope.shiftBookingSearchData.polTo = ''
       if($scope.shiftBookingSearchData.voyageIdTo!=''){
        $scope.polListTo = [];
        if (newValue != '') {
           $scope.getpolListTo();
            }
       }
        if (newValue != '') {
            $scope.getSearchListonWatch($scope.shiftBookingSearchData);
        }
    });
    
    $scope.$watch('shiftBookingSearchData.pod', function(newValue, oldValue) {
        $scope.shiftBookingSearchData.podTo = ''
       if($scope.shiftBookingSearchData.voyageIdTo!=''){
        $scope.podListTo = [];
          if (newValue != '') {
           $scope.getpodListTo();
            }
       }
        if (newValue != '') {
            $scope.getSearchListonWatch($scope.shiftBookingSearchData);
        }
    });
	
	$scope.$watch('shiftBookingSearchData.fpod', function(newValue, oldValue) {
        $scope.shiftBookingSearchData.fpodTo = ''
        if (newValue != '') {
            $scope.getSearchListonWatch($scope.shiftBookingSearchData);
        }
    });
    
    $scope.$watch('shiftBookingSearchData.exvoyage', function(newValue, oldValue) {
        if (newValue != '') {
            $scope.getSearchListonWatch($scope.shiftBookingSearchData);
        }
    });

    $scope.getpolList = function() {
        $scope.tempList = SHIFTBOOKING.getpolList($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.polList = data;
        });

    };

    $scope.getpodList = function() {
        $scope.tempList = SHIFTBOOKING.getpodList($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.podList = data;
        });

    };
    /*$scope.getfpodList = function() {
        $scope.tempList = SHIFTBOOKING.getfpodList($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.fpodList = data;
        });

    };*/
    $scope.getfpodList = function() {
    $http.get('app/TransQuotSel/getPort').success(function(datas) {
        $scope.fpodList = datas;
    }).error(function(datas) {

    });
    };
    $scope.getslotList = function() {
        $scope.tempList = SHIFTBOOKING.getslotList($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.slotList = data;
        });

    };

    $scope.getcustomerList = function() {
        $scope.tempList = SHIFTBOOKING.getcustomerList($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.customerList = data;
        });

    };

    // Shift To

    $scope.getpolListTo = function() {
        $scope.tempList = SHIFTBOOKING.getpolListTo($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.polListTo = data;
        });

    };

    $scope.getpodListTo = function() {
        $scope.tempList = SHIFTBOOKING.getpodListTo($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.podListTo = data;
        });

    };

    $scope.getslotListTo = function() {
        $scope.tempList = SHIFTBOOKING.getslotListTo($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.slotListTo = data;
        });

    };

    $scope.getcustomerList = function() {
        $scope.tempList = SHIFTBOOKING.getcustomerListTo($scope.shiftBookingSearchData);
        $scope.tempList.then(function(data) {
            $scope.customerListTo = data;
        });

    };

    // End

    $scope.getList();

    $scope.deleteRow = function(bookingDetailId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = '/booking/shiftBooking/deleteBookingRequest';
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
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("BookingRequest Deleted Successfully");
                } else
                    logger.logError("Error in Delete BookingRequest!");
            }).error(function(data) {
                logger.logError("Error in Delete BookingRequest!");
            });

        }, function(remarks) {
            console.log('Modal promise rejected. Remarks: ', remarks);
        });

    };

    // navigate to add page
    $scope.add = function() {
        $location.path('/booking/bookingrequest/add');
    };

    // navigate to edit page
    $scope.editbookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/edit/' + bookingReqId);

    };

    $scope.viewBookingRequest = function(bookingReqId) {
        $location.path('booking/bookingrequest/view/' + bookingReqId);

    }

    // excel

    // $scope.hideAddIcon=true;
    // $scope.hideEditIcon=true;

    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope : $scope
        });
    };

    $rootScope.uploadFile = function(element) {

        console.log("excel file");
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

    $rootScope.uploadBookingRequest = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for ( var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "/booking/shiftBooking/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            logger.logSuccess("File Uploaded Successfully");
                        } else {
                            logger.logError("Fail to Upload");
                        }

                    }

                });
            }

        }
    }

});
