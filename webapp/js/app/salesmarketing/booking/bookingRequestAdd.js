'use strict';
app.controller('bookingAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $filter, $modal, utilsService, 
        sharedProperties, $state, bookingService, $controller, bookingTotalService, validationService, toaster, $timeout) {
    var bookingHandson;
    var bookingsplitteus = [];
    // Added for Chart
    $scope.data4 = [];
    var customerarray = [];

    $scope.slotArrayOnLoadList = [];
    $scope.bookingReqId='';
    var copycustomerarray = {
        customer : '',
        tues : '',
        weight : ''
    };

    var slotarray = [];
    var copyslotarray = {
        slot : '',
        tues : '',
        weight : ''
    };
    // Added for SSF
    var ssfteus = 0;
    $scope.totals = 0;
    
    $scope.subSlotList =[];
    $scope.priorityList = [];
    $scope.allocationList = [];
    $scope.polList = [];
    $scope.hansonpayer = [];
    $scope.stackList = [];
    $scope.handsonpolvalue = [];
    $scope.hansonstackList = [];
    $scope.podListhands = [];
    $scope.polListhands = [];
    $scope.vesselcapacity = 0;
    $scope.initailweight = 0;
    $scope.slotallocteus = 0;
    $scope.slotallocweight = 0;
    $scope.slotallocpercentage = 0;
    $scope.slotutilteus = 0;
    $scope.slotutilweight = 0;
    $scope.slotutilpercentage = 0;
    $scope.onloadList = [];
    // Added for SSF
    $scope.ssfallocteus = 0;
    $scope.ssfallocweight = 0;
    $scope.ssfallocpercentage = 0;
    $scope.ssfutilteus = 0;
    $scope.ssfutilweight = 0;
    $scope.ssfutilpercentage = 0;
    $scope.slotweightpercentage = 0;
    $scope.payerlist = [];
    $scope.totalallocation = 0;
    $scope.totalutilized = 0;
    $scope.mloList = [];
    $scope.validated = false;
    $scope.handson;
    $scope.robList = [];
    $scope.isRobView = false;
    $scope.podList = [];
    $scope.polList = [];
    $scope.isDraft = false;
    $scope.bookingRequest = {
		mloshtname:'',
            subslot:'',
            subSlot:'',
        bookReqDt : '',
        mode : '',
        transhipmentType : '',
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        vesselCapacity : '',
        slotallocteus : 0,
        slotallocweight : 0,
        slotallocpercentage : 0,
        slotutilteus : 0,
        slotutilweight : 0,
        slotutilpercentage : 0,
        slotweightpercentage : 0,
        totalallocation : 0,
        totalutilized : 0,
        moves : 0,
        tm20 : 0,
        tm40 : 0,
        tm45 : 0,
        td20 : 0,
        td40 : 0,
        td45 : 0,
        tr20 : 0,
        tr40 : 0,
        toog20 : 0,
        toog40 : 0,
        toogsl : 0,
        tri20 : 0,
        tri40 : 0,
        tmh40 : 0,
        tdh40 : 0,
        trh40 : 0,
        tdi20 : 0,
        tdi40 : 0,
        tdi45 : 0,
        tmi20 : 0,
        tmi40 : 0,

        todo20 : 0,
        todo40 : 0,
        toogi20 : 0,
        toogi40 : 0,

        tflexi20 : 0,
        tflexi40 : 0,
        tim51_20 : 0,
        tim51_40 : 0,
        portiso :'',

        isEdit : false
    };
    
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }   
    

    $scope.pod = [];
    $scope.fpod = [];
    $scope.mloList = [];
    $scope.port = [];
    $scope.portIsoList = [];
    $scope.portIsoMap = {};
    
    $scope.polBasedLoad = true;
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        onDropdownHide : function(event) {
            $timeout(function() {
                if($scope.pol==undefined || $scope.pol==null || $scope.pol.length==0){
                    $scope.polBasedLoad = true;;
                }else {
                    $scope.polBasedLoad = false;                    
                }
            }, 2);

        }
    });

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
    });
    $(".multiselect").addClass("width_100 input-sm line-height-5");

    $scope.loadSubmitData = function() {
        $('.LoadingIndicator').show();
        if (bookingHandson != undefined) {
            bookingHandson.loadData([]);
        }
        polList();
    };

    $http.get('booking/request/getPayer').success(function(datas) {
        $scope.hansonpayer = datas; 

        if (bookingHandson) {
            var columnsval = bookingTotalService.getColumnProperties(
                $scope.quotationList, $scope.mloList, $scope.hansonstackList, 
                $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, 
                $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, 
                $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent
            );
            bookingHandson.updateSettings({ columns: columnsval });
        }
    }).error(function() {
        logger.logError("Error loading  Payer List");
    });
    
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mloListNew = datas.lQuotationBean;
        $scope.cleardata('mloshortname_id');
    }).error(function(data) {

    });
    
    $http.get('app/TransQuotSel/getPort').success(function(datas) {
        $scope.port = datas;
        $scope.cleardata('fpod_id');
    }).error(function(data) {

    });
    
    $http.get('booking/request/getportisomaster').success(function(data) {
        $scope.portIsoList = [];
        $scope.portIsoMap = {};
        $scope.portisoList = data.portisoList;
        angular.forEach(data.portisoList, function(value) {
            $scope.portIsoList.push(value.id || value.port_code || value.text);
        });
        angular.forEach(data.portList, function(value) {
            $scope.portIsoMap[value.id] = value.text;
        });
        bookingTotalService.setPortIsoSourceList($scope.portIsoList);
        bookingTotalService.setPortIsoMap($scope.portIsoMap);
    }).error(function() {
        logger.logError("Error loading Port ISO List");
    });
    $scope.generateSel('fpod_id');
    $scope.generateSel('mloshortname_id');

    
    // for validation
    $rootScope.isEdit = false;
    $scope.validate = function(bookingRequestForm, bookingRequest) {
        $('#add,#update').attr('disabled', true);
        $scope.pol = '';
        $scope.pod = '';
        var errorObj = {};
        var errorMsg = "Same Values repeated for the columns Customer, POL, POD, FPOD, Stack, Slot, SubSlot, Invoice To, Shipment, Special,Billing Terms.";
        bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
        /*$timeout(function() {
            var errorKey = bookingTotalService.getHandsonTotalValidation(bookingHandson, $filter);
            errorObj[errorKey.join()] = errorMsg;
            if (errorKey.length == 0) {
                if (!$rootScope.isEdit) {
                    $scope.saveBooking(bookingRequestForm, bookingRequest);
                } else {
                    $scope.updateBooking(bookingRequestForm, bookingRequest);

                }
            } else {
                logger.logError('Please correct the errors' + logger.getErrorHtml(errorObj));
                $('#add,#update').attr('disabled', false);
            }
        }, 1000);*/
        if (!$rootScope.isEdit) {
            $scope.saveBooking(bookingRequestForm, bookingRequest);
        } else {
            $scope.updateBooking(bookingRequestForm, bookingRequest);

        }
    };

    $scope.validateSaveAsDraft = function(bookingRequestForm, bookingRequest) {
        $('#saveAsDraft').attr('disabled', true);
        $scope.pod = '';
        $scope.saveDraftBooking(bookingRequestForm, bookingRequest);
    };

    $scope.getDraftValues = function() {
        $('.LoadingIndicator').show();
        var bookingFilter = new BookingFilter($scope.bookingRequest.vesselId, $scope.bookingRequest.voyageNo, $scope.pol, $scope.pod, $scope.fpod,$scope.slot,$scope.subSlot, $scope.mloshtname);
        $scope.bookResult = bookingTotalService.getPolBasedDraftBookings(bookingFilter);
        $scope.isDraft = true;
        $scope.bookResult.then(function(data) {
            $('.LoadingIndicator').hide();
            if (data.bookingRequest.length > 0) {
                $scope.isDraft = false;
                console.log(bookingHandson.getData().length)
                var availableRecords = $filter('filter')(bookingHandson.getData(), {
                    mlo : '!' + ''
                }, true);
                console.log(availableRecords)
                angular.forEach(data.bookingRequest, function(valu, ind) {
                    availableRecords.push(valu);
                });
                console.log(availableRecords)
                data.bookingRequest = [];
                console.log(data.bookingRequest)
                angular.forEach(availableRecords, function(valu, ind) {
                    data.bookingRequest.push(valu);
                });
                console.log(data.bookingRequest)
                bookingHandson.loadData([]);
                handson(data.agent);
                $scope.loadHandsonTable();
                $scope.getMoves($scope.bookingRequest.voyageNo, $scope.polListhands);
                $scope.FetchPort();
                $scope.onChangeVoyage(data);
                if (data.portsSplitList != null) {
                    $scope.slotheader = data.portsSplitList.slotSet;
                    $scope.slotReportList = data.portsSplitList.resultList;
                }
                bookingTotalService.initBookingTotalData(bookingHandson);
            } else {
                logger.log("No Draft Records Found!");
                $scope.isDraft = false;
                $('.LoadingIndicator').hide();
            }
        });

    };

    $scope.bookingRequest.mode = "A";
    $scope.bookingRequest.transhipmentType = 'BOOKING';

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();

    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }

    var today = dd + '/' + mm + '/' + yyyy;

    $scope.bookingRequest.bookReqDt = today;

    $scope.cancel = function() {
        $state.go('app.salesmarketing.bookingrequest.list');
    };

    $scope.getDropdownvalue = function() {
        $http.get('booking/request/dropdownLists?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.slotList = data.slotList;
            $scope.subSlotList = data.subSlotList;
            $scope.mlo = data.mloList;
            angular.forEach(data.mloList, function(value, key) {
                $scope.mloList.push(value.mloshort);
            });

            // $scope.mloList = data.mloList;
            $scope.fpodList = data.fpodList;
            $scope.vesselList = data.vesselList;
            // $scope.voyageList = data.voyageDirectList;
            $scope.stackList = data.stackList;
            $scope.hansonstack = [];
            $scope.hansonslot = [];
            $scope.hansonSubslot = [];
            $scope.hansonfpod = [];

            angular.forEach(data.slotList, function(value, key) {
                $scope.hansonslot.push(value.slotShortName);
            });

            angular.forEach(data.subSlotList, function(value, key) {
                $scope.hansonSubslot.push(value.slotShortName);
            });

            $scope.hansonslotList = $scope.hansonslot;
            $scope.hansonsubslotList = $scope.hansonSubslot;

            angular.forEach(data.fpod, function(value, key) {
                $scope.hansonfpod.push(value.id);

            });
            angular.forEach(data.stackList, function(value, key) {
                $scope.hansonstack.push(value.stackCode);
            });
            $scope.hansonfpodList = angular.copy($scope.hansonfpod);
            $scope.defaultvesselList = angular.copy($scope.vesselList);
            $scope.hansonstackList = $scope.hansonstack;

        });

    };

    $scope.getDropdownvalue();

    // Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            $scope.robList = [];
            $scope.isRobView = false;
        });
    };

    $scope.$watch('bookingRequest.vesselId', function(newValue, oldValue) {
        if (bookingHandson != undefined) {
            $scope.disableEventsPol();
        }
        angular.isDefined(bookingHandson) ? bookingHandson.loadData([]) : '';
        if (newValue != '' && newValue != undefined) {
            $scope.onChangeVessel($scope.bookingRequest.vesselId);
        } else {
            $scope.voyageNo = '';
            $scope.bookingRequest.voyageNo = '';
            if ($scope.bookingRequest.vesselId == '') {
                $scope.voyageList = $scope.defaultvoyageList;
            }
        }
    });
    // on change of voyage
    $scope.$watch('bookingRequest.voyageNo', function(newValue, oldValue) {
        if (bookingHandson != undefined) {
            bookingHandson.loadData([]);
            $scope.disableEventsPol();
        } else {
            $scope.disableEventsPol();
        }
        if (newValue != '' && newValue != undefined) {

            $scope.isRobView = false;
            $scope.robList = [];

            var selectedItem = $filter('filter')($scope.voyageList, {
                id : $scope.bookingRequest.voyageNo
            }, true)[0];
            $scope.bookingRequest.sectorId = selectedItem.sectorId;

            $scope.sectorDropDownList();

        } else {
            $scope.bookingRequest.sectorId = ''
            $scope.sectorList = [];
        }
    });

    $scope.$watch('bookingRequest.portiso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var dataObject = {
                bookingDate : $scope.bookingRequest.bookReqDt,
                vesselId : $scope.bookingRequest.vesselId,
                sectorId : $scope.bookingRequest.sectorId,
                voyage : $scope.bookingRequest.voyageNo,
                portiso : newValue
            };

            $scope.polList = [];
            $http.post('booking/request/getportbasedISO', dataObject).success(function(data) {
                $scope.hansonpol = [];
                angular.forEach(data.portList, function(value, key) {
                    $scope.hansonpol.push(value.portCode);
                });

                $scope.polListhands = angular.copy($scope.hansonpol);
                $scope.polList = angular.copy($scope.hansonpol);
                
                if ($scope.polList.length === 1) {
                    $scope.pol = [$scope.polList[0]];
                    $scope.polBasedLoad = false;
                } else {
                    $scope.pol = [];
                }

                $timeout(function() {
                    // Command the UI to match the scope
                    if ($scope.polList && $scope.polList.length === 1) {
                        $('#pol').multiselect('select', $scope.polList[0]);
                    } else {
                        $('#pol').multiselect('deselectAll', false);
                    }
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                }, 2, false);

                if (bookingHandson != undefined) {
                    $scope.FetchPort();
                }
            }).error(function(data) {
            });
        }
    });
    
    function BookingFilter(vesselId, voyageId, pol, pod, fpod, slot,subSlot,mloShrtNm) {
        this.vesselId = vesselId;
        this.voyageId = voyageId;
        this.pol = pol;
        this.pod = pod;
        this.fpod = fpod;
        this.slot = slot;
        this.subSlot = subSlot;
        this.mloShtName = mloShrtNm;

    }

    $scope.disableEventsPol = function() {
        $('#pol').multiselect('deselectAll', false);
        $('#pol').multiselect('updateButtonText');
        $('#pod').multiselect('deselectAll', false);
        $('#pod').multiselect('updateButtonText');
        $('#fpod_id').multiselect('deselectAll', false);
        $('#fpod_id').multiselect('updateButtonText');
        $('#mloshortname_id').multiselect('deselectAll', false);
        $('#mloshortname_id').multiselect('updateButtonText');
        $scope.polList = [];
        $scope.podList = [];
        $scope.polBasedLoad = true;
    }
    
    var stackValidator = function(value, callback) {
        setTimeout(function() {
            var stack = [];
            if (value.indexOf(',') > -1) {
                stack = value.split(',')
            } else {
                stack.push(value);
            }
            var result = bookingTotalService.checkValidStack(stack, $scope.hansonstackList)
            callback(result);
        }, 10);
    };

    function polList() {
        if ($scope.pol != undefined && $scope.pol.length > 0) {
            var polList = angular.copy($scope.pol);
            var podList = $scope.pod.length;
            $scope.pod = podList == 0 ? [] : $scope.pod;
            var fpodList = $scope.fpod.length;
            $scope.fpod = fpodList == 0 ? [] : $scope.fpod;
            var bookingFilter = new BookingFilter($scope.bookingRequest.vesselId, $scope.bookingRequest.voyageNo, $scope.pol, $scope.pod,$scope.fpod,$scope.slot,$scope.subSlot,$scope.mloshtname);
            $scope.bookResult = bookingTotalService.getPolBasedBookings(bookingFilter);
            $scope.bookResult.then(function(data) {
                $('.LoadingIndicator').hide();
                if(data.bookingRequestHeader!=null && data.bookingRequestHeader!=undefined){
                    $scope.bookingReqId=data.bookingRequestHeader.bookingRequestNo;                    
                }
                $http.get('booking/request/getQuotationList', { 
                    params: { 
                        vessel: $scope.bookingRequest.vesselId, 
                        voyage: $scope.bookingRequest.voyageNo, 
                        pol: $scope.pol.join(',') 
                    } 
                }).success(function(quotData) {
                    if(quotData.success) {
                        $scope.quotationList = quotData.quotationList;
                    }

                    // --- KEY CHANGE START: CHECK IF INSTANCE EXISTS ---
                    if (!bookingHandson) {
                        // Create the table only if it doesn't exist
                        handson(data.agent); 
                        $scope.loadHandsonTable(); 
                    } else {
                        // If it exists, just update the dropdown lists and settings
                        bookingHandson.updateSettings({
                            columns: bookingTotalService.getColumnProperties(
                                $scope.quotationList, $scope.mloList, $scope.hansonstackList, $scope.polListhands, 
                                $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, 
                                $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, 
                                stackValidator, $scope.decimalRegExp, $scope.isAgent
                            )
                        });
                    }
                    // --- KEY CHANGE END ---

                    // Load the data into the existing/new instance
                    $scope.onChangeVoyage(data); 

                    $scope.getMoves($scope.bookingRequest.voyageNo, $scope.polListhands);
                    $scope.FetchPort();
                    
                    if (data.portsSplitList != null) {
                        $scope.slotheader = data.portsSplitList.slotSet;
                        $scope.slotReportList = data.portsSplitList.resultList;
                    }
                    
                    bookingTotalService.initBookingTotalData(bookingHandson);
                });
            });
        }
    };

    /*
     * $scope.$watch('pod', function(newValue, oldValue) { if (newValue != '' &&
     * bookingHandson !=undefined) { var polSelec = angular.copy($scope.pol);
     * var podSelec = angular.copy(newValue); podSelec = podSelec.split("-");
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter);
     * bookingTotalService.filterPolPodBased
     * (bookingHandson,'',newValue,$filter); var total =
     * bookingTotalService.loadSelectedPod(bookingHandson,newValue);
     * console.log(total); }else{ $scope.pod = ''; if(bookingHandson !=undefined &&
     * $scope.pol !=''){
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter);
     * bookingTotalService.filterPolPodBased
     * (bookingHandson,$scope.pol,null,$filter); }else if(bookingHandson
     * !=undefined){
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter); } } });
     */

//    $scope.$watch('slot', function(newValue, oldValue) {
//        if (newValue != '' && bookingHandson != undefined) {
//            bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//            bookingTotalService.filterSlotBased(bookingHandson, $scope.pod, newValue, $filter);
//        } else {
//            // $scope.pod = '';
//            if (bookingHandson != undefined && $scope.pol != '') {
//                bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//                bookingTotalService.filterSlotBased(bookingHandson, $scope.pod, newValue, $filter);
//            } else if (bookingHandson != undefined) {
//                bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//            }
//        }
//    });

    
    $scope.getportiso = function(data) {
        $scope.portisoList = [];
        
        $http.post('booking/request/getportiso', data).success(function(data) {
        	
        	$scope.portisoList = data.portisoList;
            
        }).error(function(data) {
        });

    };

    
    $scope.getVoyageDropDownList = function(data) {
        // $http.get('booking/request/voyageBasedList?vesselId=' +
        // $scope.bookingRequest.vesselId + '&voyageId=' +
        // $scope.bookingRequest.voyageNo).success(function(data){
        // $scope.onChangeVoyage(data);
//        $scope.polList = [];
        if (data.robListView.bookingRequest != undefined) {
            if (data.robListView.bookingRequest.length == 0) {
                $scope.isRobView = false;
            }
        }
        $scope.robList = data.robListView.bookingRequest;
        if (data.bookingRequestHeader != null) {
            $scope.bookingRequest.bookingRequestNo = data.bookingRequestHeader.bookingRequestNo;
        }
        $scope.podList = data.podList;
        $scope.hansonpod = [];
        angular.forEach(data.podList, function(value, key) {
            $scope.hansonpod.push(value.portCode);

        });
        $scope.podListhands = angular.copy($scope.hansonpod);
        $scope.podList = angular.copy($scope.hansonpod);

        $scope.hansonpol = [];
        angular.forEach(data.portList, function(value, key) {
            $scope.hansonpol.push(value.portCode);
        });

        $scope.polListhands = angular.copy($scope.hansonpol);
        $scope.polList = angular.copy($scope.hansonpol);

        $timeout(function() {
            $('#pod').multiselect('deselectAll', false);
            $('#pod').multiselect('updateButtonText');
            $("#pod").multiselect('rebuild');
        }, 2, false);

        // });
    };

    $scope.sectorDropDownList = function() {
        var bookingDate = $scope.bookingRequest.bookReqDt;
        var dataObject = {
            bookingDate : bookingDate,
            vesselId : $scope.bookingRequest.vesselId,
            sectorId : $scope.bookingRequest.sectorId,
            voyage : $scope.bookingRequest.voyageNo
        };
        // Load priority ,vesselcapacity,weight values
        $http.post('booking/request/sectorBasedList', dataObject).success(function(data) {
            $scope.priorityList = data.listBookingRequestBean;
            console.log($scope.priorityList);
            $scope.allocationList = data.allocationList;
            $scope.fetchAllocationEdit($scope.slotarray, $scope.allocationList);
            $scope.initailweight = data.weight;
            $scope.vesselcapacity = data.vesselCapacity;
            $scope.totalallocation = $scope.vesselcapacity;
          $scope.getVoyageDropDownList(data)
            $scope.getportiso(dataObject)
            
        }).error(function(data) {
        });

    }
    $scope.getRobList = function(voyageNo) {
        var obj = {
            voyageNo : voyageNo
        };
        $http.post('booking/request/robList', obj).success(function(data) {
            console.log(data)
            if (data.bookingRequest != undefined) {
                if (data.bookingRequest.length == 0) {
                    $scope.isRobView = false;
                }
            }
            $scope.robList = data.bookingRequest;
        }).error(function(data) {
        });
    }
    $scope.viewRob = function() {
        if ($scope.robList.length > 0) {
            $scope.isRobView = true;
        } else {
            $scope.isRobView = false;
        }
    }

    // getService
    $scope.onChangeVoyage = function(data) {
        bookingHandson.loadData([]);
        // $http.get('booking/request/checkAvailVoyage?vesselId=' +
        // $scope.bookingRequest.vesselId + '&voyageId=' +
        // voyageNo).success(function(data) {
        for ( var i = 0; i < 15; i++) {
            if($scope.pol.length == 1){
                var pol=$scope.pol[0];
                var json = bookingTotalService.getBookingJsonForOnePol(pol);
            }else{
                var json = bookingTotalService.getBookingJson();
            }
    

            // fetch available booking and append empty rows with this
            if (data.bookingRequest != null && data.bookingRequest != undefined) {
                data.bookingRequest.push(json);
            } else {
                data.bookingRequest = [];
                data.bookingRequest.push(json);
            }

        }
        $scope.onloadList = data.bookingRequest;
        bookingHandson.loadData($scope.onloadList);
        bookingTotalService.getMloInit(bookingHandson);
        bookingTotalService.initBookingTotalData(bookingHandson);

        // calculation for the bottom table
        var rlen = bookingHandson.countRows();
        var a = 0, total = 0, weight = 0, w = 0, toogsl = 0;
        var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
        for ( var i = 0; i < rlen; i++) {
            a = 0;
            w = 0;
            var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl');

            var fulltotal = bookingTotalService.getFullTotal(bookingHandson, i);
            // console.log(i+"totTues"+fulltotal);
            w = bookingTotalService.getRowWeight(bookingHandson, i);
            tw = bookingTotalService.getRowTotal20Weight(bookingHandson, i);
            fw = bookingTotalService.getRowTotal40Weight(bookingHandson, i);
            ld = bookingTotalService.getLoadingWeight(bookingHandson, i);
            md = bookingTotalService.getEmptyContainers(bookingHandson, i);
            cont = bookingTotalService.getContainer(bookingHandson, i);

            total += fulltotal;
            weight += w;
            toogsl += oogsl;
            twenty += tw;
            fourty += fw;
            laden += ld;
            mdcont += md;
            totcont += cont;
            $scope.toogsl = toogsl;

            $scope.totals = total;
            $scope.weight = weight;
            $scope.twenty = twenty;
            $scope.fourty = fourty;
            $scope.laden = laden;
            $scope.mdcont = mdcont;
            $scope.totcont = totcont;
            $scope.bookingRequest.tm20 = getonavailbookTm20('m20');
            // console.log(" $scope.bookingRequest.tm20"+
            // $scope.bookingRequest.tm20);
            $scope.bookingRequest.tm40 = getonavailbookTm20('m40');
            $scope.bookingRequest.tm45 = getonavailbookTm20('m45');
            $scope.bookingRequest.td20 = getonavailbookTm20('d20');
            $scope.bookingRequest.td40 = getonavailbookTm20('d40');
            $scope.bookingRequest.td45 = getonavailbookTm20('d45');
            $scope.bookingRequest.tr20 = getonavailbookTm20('r20');
            $scope.bookingRequest.tr40 = getonavailbookTm20('r40');
            $scope.bookingRequest.toog20 = getonavailbookTm20('oog20');
            $scope.bookingRequest.toog40 = getonavailbookTm20('oog40');
            $scope.bookingRequest.tri20 = getonavailbookTm20('ri20');
            $scope.bookingRequest.tri40 = getonavailbookTm20('ri40');
            $scope.bookingRequest.tmh40 = getonavailbookTm20('mh40');
            $scope.bookingRequest.tdh40 = getonavailbookTm20('dh40');
            $scope.bookingRequest.trh40 = getonavailbookTm20('rh40');
            $scope.bookingRequest.tdi20 = getonavailbookTm20('di20');
            $scope.bookingRequest.tdi40 = getonavailbookTm20('di40');

            $scope.bookingRequest.tdi45 = getonavailbookTm20('di45');

            $scope.bookingRequest.tmi20 = getonavailbookTm20('mi20');
            $scope.bookingRequest.tmi40 = getonavailbookTm20('mi40');

            $scope.bookingRequest.todo20 = getonavailbookTm20('odo20');
            $scope.bookingRequest.todo40 = getonavailbookTm20('odo40');

            $scope.bookingRequest.toogi20 = getonavailbookTm20('oogi20');
            $scope.bookingRequest.toogi40 = getonavailbookTm20('oogi40');

            $scope.bookingRequest.tflexi20 = getonavailbookTm20('flexi20');
            $scope.bookingRequest.tflexi40 = getonavailbookTm20('flexi40');
            $scope.bookingRequest.tim51_20 = getonavailbookTm20('im51_20');
            $scope.bookingRequest.tim51_40 = getonavailbookTm20('im51_40');
            $scope.bookingRequest.toogsl = getonavailbookTm20('oogsl');

            bookingHandson.updateSettings({
                cells : function(row, col, prop) {
                    var cellProperties = {};
                    var rowObj = bookingHandson.getData()[row];
                    if (typeof rowObj != "undefined") {
                        var rowObj = bookingHandson.getData()[row];
                        if (typeof rowObj != "undefined") {
                            if (bookingHandson.getData()[row]['approvedBy'] === 'Y' && col != 0) {
                                cellProperties.readOnly = true;
                            }
                            if (bookingHandson.getData()[row]['proformaReciptNo'] != null && bookingHandson.getData()[row]['proformaReciptNo'] != undefined && bookingHandson.getData()[row]['proformaReciptNo'] != 'N' && col != 0) {
                            	//cellProperties.readOnly = true;
                            }
                            /*
                                 * else if(col ==0 &&
                                 * bookingHandson.getData()[row]['approvedBy'] !=
                                 * 'Y'){ cellProperties.readOnly = true; }
                                 */
           
                            var bookdtlid = rowObj.bookingDetailId;
                            if (bookdtlid != undefined) {
                                if (col != 0 && bookingHandson.getData()[row]['draftVal'] === 'DRAFT' && bookdtlid.startsWith('D')) {
                                    // cellProperties.renderer =
                                    // firstRowRenderer;
                                    $('#bookingRequestHandson').find('tr:eq(' + (row + 1) + ')').attr('id', (row + 1)).find('td.htNumeric').css('background-color', '#FFB6C1  !important)');
                                    $('#bookingRequestHandson').find('tr:eq(' + (row + 1) + ')').attr('id', (row + 1)).find('td.htAutocomplete').css('background-color', '#FFB6C1  !important)');
                                    /*
                                     * $('#bookingRequestHandson').find('tr:eq('+(row+1)+')').attr('id',(row+1)).find('td.current').css('background-color',
                                     * '#FFB6C1 !important)');
                                     * $('#bookingRequestHandson').find('tr:eq('+(row+1)+')').attr('id',(row+1)).find('td.current').css('background-color',
                                     * '#FFB6C1 !important)');
                                     */$('#bookingRequestHandson').find('tr:eq(' + (row + 1) + ')').attr('id', (row + 1)).find('th.htNumeric').css('background-color', '#FFB6C1  !important)');
                                    $('#bookingRequestHandson').find('tr:eq(' + (row + 1) + ')').attr('id', (row + 1)).find('th.htAutocomplete').css('background-color', '#FFB6C1  !important)');

                                    /*
                                     * $('.handsontable').find('tr:nth-child(odd):eq('+(row+1)+')').attr('id',(row+1)).find('td').css('background-color',
                                     * '#ff0000 !important)');
                                     * $('.handsontable').find('tr:nth-child(even):eq('+(row+1)+')').attr('id',(row+1)).find('td').css('background-color',
                                     * '#ff0000 !important)');
                                     */
                                }
                            }
                        }
                    }

                    return cellProperties;
                }
            })

            if ($scope.totals > 0) {
                $scope.totalutilized = $scope.totals;
                $scope.graphonLoad(bookingHandson, $scope.totals);
            } else {
                $scope.totalutilized = 0;
            }

            // calculation for addtion of total tues as we add values to the
            // slot
            if (bookingsplitteus.length == 0) {

                var jsonbookspl = {
                    slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                    total : fulltotal,
                    weight : w
                }
                bookingsplitteus.push(jsonbookspl);

            } else if (bookingsplitteus.length > 0 && bookingHandson.getDataAtRowProp(i, 'slotShortName') != '' && bookingHandson.getDataAtRowProp(i, 'slotShortName') != undefined) {

                var obj = [];
                obj = $filter('filter')(bookingsplitteus, {
                    slot : bookingHandson.getDataAtRowProp(i, 'slotShortName')
                });
                if (obj != undefined && obj.length > 0) {
                    // have to analyse
                    var totalspli = fulltotal;
                    var weightspli = w;
                    var removearr = [];
                    removearr = bookingsplitteus.filter(function(el) {
                        return el.slot == bookingHandson.getDataAtRowProp(i, 'slotShortName');
                    });

                    totalspli = removearr[0].total + totalspli
                    weightspli = removearr[0].weight + weightspli
                    var jsonbookspl = {
                        slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                        total : totalspli,
                        weight : weightspli
                    }
                    removearr = bookingsplitteus.filter(function(el) {
                        return el.slot !== bookingHandson.getDataAtRowProp(i, 'slotShortName');
                    });
                    removearr.push(jsonbookspl);
                    bookingsplitteus = removearr;
                } else {
                    var jsonbookspl = {
                        slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                        total : fulltotal,
                        weight : w
                    }
                    bookingsplitteus.push(jsonbookspl);

                }
            }

        }
        // to get pol-pod split table at the bottom
        if (data.bookingRequest != null && data.portsSplitInitialList != undefined) {
            $scope.slotheader = data.portsSplitInitialList.slotSet;
            $scope.slotReportList = data.portsSplitInitialList.resultList;
        }
        $scope.slotarray = data.bookingRequest;

        function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
            td.style.color = 'green';
            if (col >= 8 && col < 34) {

                td.style.textAlign = 'right';
            } else {
                td.style.textAlign = 'left';
            }
            $('.del_voyage:eq(' + value + ')').closest('tr').find('td[rowspan]:last').css('background', 'rgb(229, 247, 7)')
            // $('#bookingRequestHandson').find('tr td').css('background-color',
            // '#ff0000');
        }
        ;
        function getonavailbookTm20(m20) {
            var sum = 0;
            angular.forEach(data.bookingRequest, function(dat, key) {
                /* if (key != 15) { */
                sum = sum + dat[m20];
                /* } */
            });
            return sum;
        }
        // });

    };

    // util calculation on load ....ie when we select voyage
    $scope.fetchAllocationEdit = function(slotarray, allocationList) {
        if (slotarray != undefined) {
            for ( var i = 0; i < slotarray.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    console.log("slotArray on load")
                    console.log($scope.allocationList);
                    if (value.slotCode == slotarray[i].slot) {
                        value.slotutilteus = slotarray[i].tues;
                        value.slotutilweight = slotarray[i].weight;

                        $scope.allocationList[key].slotutilteus = slotarray[i].totTues;
                        $scope.allocationList[key].slotutilweight = slotarray[i].weight;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotutilpercentage = 0;
                        }

                        // weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }
                        //

                        var graphTeus = slotarray[i].tues;
                        // $scope.graphEdit($scope.vesselcapacity,
                        // $scope.totalutilized);

                    }

                });

            }
        }
    }

    $scope.fetchOnChangeSlot = function(slotarray, bookingsplitteus) {
        var totalUtil = 0;
        for ( var i = 0; i < bookingsplitteus.length; i++) {
            angular.forEach($scope.allocationList, function(value, key) {
                console.log(value.slotName);
                if (value.slotName == bookingsplitteus[i].slot) {
                    $scope.allocationList[key].slotutilteus = bookingsplitteus[i].total;
                    value.slotutilteus = bookingsplitteus[i].total;
                    $scope.allocationList[key].slotutilweight = bookingsplitteus[i].weight;
                    totalUtil += value.slotutilteus;
                    var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        value.slotutilpercentage = newnumber + '%';
                    } else {
                        value.slotutilpercentage = 0;
                    }
                    // weight percentage
                    var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                    var newnumber = totalweightPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotweightpercentage = 0;
                    }
                    //
                }
                if (value.slotName == 'MARSALINER') {
                }
            });
            if ($scope.totals > 0) {
                $scope.totalutilized = $scope.totals;
            } else {
                $scope.totalutilized = 0;
            }
        }
    }

    $scope.graphonLoad = function(bookingHandson, graphTeus) {
        if (bookingHandson != undefined && $scope.hansonpol != undefined) {
            var handsonData = bookingHandson.getData();
            var totalSum = [];
            for ( var i = 0; i < $scope.hansonpol.length; i++) {
                /* Sum for pol Starts */
                var polSum = 0;
                var polgroupSum = 0;
                var podSum = 0;
                var podgroupSum = 0;
                var selectedPolList = $filter('filter')(handsonData, {
                    pol : $scope.hansonpol[i]
                }, true);
                polSum = $scope.portTotalSum(selectedPolList);

                if (i != 0) {
                    var subTotalList = [];
                    for ( var k = 0; k < i; k++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pol : $scope.hansonpol[k]
                        }, true);
                        for ( var l = 0; l < selectedList.length; l++) {
                            polgroupSum += selectedList[l].totTues;
                        }
                    }
                }
                /* sum for pol ends */

                /* sum for pod starts */
                var selectedPodList = $filter('filter')(handsonData, {
                    pod : $scope.hansonpol[i]
                }, true);
                podSum = $scope.portTotalSum(selectedPodList);
                if (i != 0) {
                    var subTotalList = [];
                    for ( var n = 0; n < i; n++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pod : $scope.hansonpol[n]
                        }, true);
                        for ( var o = 0; o < selectedList.length; o++) {
                            podgroupSum += selectedList[o].totTues;
                        }
                    }
                }
                var polTotal = polSum + polgroupSum;
                var podTotal = podSum + podgroupSum;
                var total = 0;
                if (polTotal > 0) {
                    total = polTotal - podTotal;
                }
                /* sum for pod ends */
                totalSum.push(total);
            }
            // console.log(totalSum);
            if ($scope.vesselcapacity > 0) {
                var unUtilizedCapacity = $scope.vesselcapacity - 567;
                $('#container').highcharts({
                    chart : {
                        type : 'bar',
                        width : 500,
                    },
                    title : {
                        text : 'Vessel Allocation'
                    },
                    xAxis : {
                        categories : $scope.polListhands,
                        title : {
                            text : null
                        }
                    },
                    yAxis : {
                        min : 0,
                        title : {
                            text : 'Total vessel capacity consumption'
                        },
                        labels : {
                            overflow : 'justify'
                        },
                        max : unUtilizedCapacity
                    },
                    tooltip : {
                        shared : true
                    },
                    plotOptions : {
                        column : {
                            stacking : 'normal',
                            dataLabels : {
                                enabled : true,
                                color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                                style : {
                                    textShadow : '0 0 3px black'
                                }

                            }
                        },
                        series : {
                            color : 'green',
                            title : {
                                text : null
                            }
                        }
                    },
                    series : [ {
                        data : totalSum
                    } ]
                });
            }
        }

    }

    $scope.portTotalSum = function(portList) {
        var polSum = 0;
        for ( var i = 0; i < portList.length; i++) {
            polSum += portList[i].totTues;
        }
        return polSum;
    }

    $scope.speedExp = /^[0-9]{1,10}$/;
    $scope.decimalRegExp = /^[1-9]\d*(\.\d+)?$/;
    function handson(isAgent) {

        $scope.FetchPort = function() {
            $scope.isAgent = isAgent;
            var columnsval = bookingTotalService.getColumnProperties($scope.quotationList,$scope.mloList, $scope.hansonstackList, $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, stackValidator, $scope.decimalRegExp, isAgent);

            bookingHandson.updateSettings({
                columns : columnsval
            });

        };

        $scope.getMoves = function(voyageNo, polListhands) {

            var portWithoutSeq = new Array();
            for ( var index in $scope.polListhands) {
                var value = $scope.polListhands[index].split('-');

                portWithoutSeq.push(value[1]);
            }
            $scope.MovesBean = {
                voyageNo : voyageNo,
                polListhands : portWithoutSeq,
                totalmoves : 0
            };

            $http.post('booking/request/getMoves', $scope.MovesBean).success(function(datas) {
                if (datas.success) {
                    if (datas.movescal[0] == undefined) {

                        $scope.MovesBean.totalMoves = 0;

                    } else {
                        $scope.MovesBean.totalMoves = datas.movescal[0].TOTALMOVES;
                    }
                    $scope.bookingRequest.moves = 2 * ($scope.MovesBean.totalMoves);
                }
            });
        };

        var handsonStackList = angular.copy($scope.hansonstackList);
       

        $scope.loadHandsonTable = function() {
            var myData = [];
            // values what we select gets set in thi
            for ( var i = 0; i < 15; i++) {
                var json = bookingTotalService.getBookingJson();
                myData.push(json);
            }

            var container = document.getElementById('bookingRequestHandson'), save = $('save');
            bookingHandson = new Handsontable(container, {
                data : myData,
                height: 500,           
                width: '100%',
                fixedColumnsLeft : 3,
                manualColumnFreeze : true,
                stretchH : 'all',
                preventOverflow: 'horizontal', 
                viewportColumnRenderingOffset: 20,
                viewportRowRenderingOffset: 20,
                rowHeights : 30,
                contextMenu : true,
                nativeScrollbars : true,
                formulas : true,
                rowHeaders : true,
                autoWrapRow : true,
                manualColumnResize: true,
                beforeRemoveRow : function(index, amount) {
                    var isTrue = false;
                    console.log(bookingHandson.getData());
                    return $scope.contextDelete(index, amount);

                },
                // autoWrapRow : true,
                // colWidths : bookingTotalService.getColWidths(),
                colHeaders : bookingTotalService.getColHeaders(),
                columns : bookingTotalService.getColumnProperties($scope.quotationList, $scope.mloList, $scope.hansonstackList, $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent),

                cells : function(row, col, prop) {
                    var cellProperties = {};

                    if (prop == 'TOTAL_TUES') {
                        cellProperties.readOnly = true;
                    } else {
                        cellProperties.readOnly = false;
                    }
                    return cellProperties;
                },

                // afterInit: onInit,
                afterChange : function(change, source) {
                    bookingTotalService.onChangeMloPayer(change, source, bookingHandson, logger,$scope.bookingRequest.voyageNo);
                    bookingTotalService.syncPortIso(change, source, bookingHandson);
                  
                    if (source === 'paste') {
                        bookingsplitteus = [];
                        var rownum = change[0][0];

                        if (change[0][1] == 'm20') {
                            $scope.bookingRequest.tm20 = getpasteTm20('m20');
                        }
                        if (change[0][1] == 'm40') {
                            $scope.bookingRequest.tm40 = getpasteTm20('m40');
                        }

                        if (change[0][1] == 'm45') {
                            $scope.bookingRequest.tm45 = getpasteTm20('m45');
                        }

                        if (change[0][1] == 'd20') {
                            $scope.bookingRequest.td20 = getpasteTm20('d20');
                        }

                        if (change[0][1] == 'd40') {
                            $scope.bookingRequest.td40 = getpasteTm20('d40');
                        }

                        if (change[0][1] == 'd45') {
                            $scope.bookingRequest.td45 = getpasteTm20('d45');
                        }

                        if (change[0][1] == 'r20') {
                            $scope.bookingRequest.tr20 = getpasteTm20('r20');
                        }

                        if (change[0][1] == 'r40') {
                            $scope.bookingRequest.tr40 = getpasteTm20('r40');
                        }
                        if (change[0][1] == 'oog20') {
                            $scope.bookingRequest.toog20 = getpasteTm20('oog20');
                        }
                        if (change[0][1] == 'oog40') {
                            $scope.bookingRequest.toog40 = getpasteTm20('oog40');
                        }
                        if (change[0][1] == 'ri20') {
                            $scope.bookingRequest.tri20 = getpasteTm20('ri20');
                        }
                        if (change[0][1] == 'ri40') {
                            $scope.bookingRequest.tri40 = getpasteTm20('ri40');
                        }
                        if (change[0][1] == 'mh40') {
                            $scope.bookingRequest.tmh40 = getpasteTm20('mh40');
                        }
                        if (change[0][1] == 'dh40') {
                            $scope.bookingRequest.tdh40 = getpasteTm20('dh40');
                        }
                        if (change[0][1] == 'rh40') {
                            $scope.bookingRequest.trh40 = getpasteTm20('rh40');
                        }
                        if (change[0][1] == 'di20') {
                            $scope.bookingRequest.tdi20 = getpasteTm20('di20');
                        }
                        if (change[0][1] == 'di40') {
                            $scope.bookingRequest.tdi40 = getpasteTm20('di40');
                        }

                        if (change[0][1] == 'di45') {
                            $scope.bookingRequest.tdi45 = getpasteTm20('di45');
                        }

                        if (change[0][1] == 'mi20') {
                            $scope.bookingRequest.tmi20 = getpasteTm20('mi20');
                        }
                        if (change[0][1] == 'mi40') {
                            $scope.bookingRequest.tmi40 = getpasteTm20('mi40');
                        }

                        if (change[0][1] == 'odo20') {
                            $scope.bookingRequest.todo20 = getpasteTm20('odo20');
                        }
                        if (change[0][1] == 'odo40') {
                            $scope.bookingRequest.todo40 = getpasteTm20('odo40');
                        }

                        if (change[0][1] == 'oogi20') {
                            $scope.bookingRequest.toogi20 = getpasteTm20('oogi20');
                        }
                        if (change[0][1] == 'oogi40') {
                            $scope.bookingRequest.toogi40 = getpasteTm20('oogi40');
                        }

                        if (change[0][1] == 'flexi20') {
                            $scope.bookingRequest.tflexi20 = getpasteTm20('flexi20');
                        }
                        if (change[0][1] == 'flexi40') {
                            $scope.bookingRequest.tflexi40 = getpasteTm20('flexi40');
                        }
                        if (change[0][1] == 'im51_20') {
                            $scope.bookingRequest.tim51_20 = getpasteTm20('im51_20');
                        }
                        if (change[0][1] == 'im51_40') {
                            $scope.bookingRequest.tim51_40 = getpasteTm20('im51_40');
                        }

                        var rlen = bookingHandson.countRows();
                        var m20 = isNaN(this.getDataAtCell(rlen - 1, 7)) ? 0 : this.getDataAtCell(rlen - 1, 7);
                        if (m20 == null) {
                            this.setDataAtCell(rlen - 1, 7, 0, 'edit');
                        } else {
                            this.setDataAtCell(rlen - 1, 7, m20, 'edit');
                        }

                        var pasteTotal = 0, pasteCont = 0, pastetotal20 = 0, pastetotal40 = 0, pastetotempty = 0, pastetotladen = 0, pastetoogsl = 0;
                        for ( var row = 0; row <= rlen; row++) {
                            var m20 = isNaN(this.getDataAtRowProp(row, 'm20')) ? 0 : this.getDataAtRowProp(row, 'm20');
                            var m40 = isNaN(this.getDataAtRowProp(row, 'm40')) ? 0 : this.getDataAtRowProp(row, 'm40');
                            var tm40 = 2 * (isNaN(this.getDataAtRowProp(row, 'm40')) ? 0 : this.getDataAtRowProp(row, 'm40'));
                            var m45 = isNaN(this.getDataAtRowProp(row, 'm45')) ? 0 : this.getDataAtRowProp(row, 'm45');
                            var tm45 = 2 * (isNaN(this.getDataAtRowProp(row, 'm45')) ? 0 : this.getDataAtRowProp(row, 'm45'));
                            var d20 = isNaN(this.getDataAtRowProp(row, 'd20')) ? 0 : this.getDataAtRowProp(row, 'd20');
                            var d40 = isNaN(this.getDataAtRowProp(row, 'd40')) ? 0 : this.getDataAtRowProp(row, 'd40');
                            var td40 = 2 * (isNaN(this.getDataAtRowProp(row, 'd40')) ? 0 : this.getDataAtRowProp(row, 'd40'));
                            var d45 = isNaN(this.getDataAtRowProp(row, 'd45')) ? 0 : this.getDataAtRowProp(row, 'd45');
                            var td45 = 2 * (isNaN(this.getDataAtRowProp(row, 'd45')) ? 0 : this.getDataAtRowProp(row, 'd45'))
                            var r20 = isNaN(this.getDataAtRowProp(row, 'r20')) ? 0 : this.getDataAtRowProp(row, 'r20');
                            var r40 = isNaN(this.getDataAtRowProp(row, 'r40')) ? 0 : this.getDataAtRowProp(row, 'r40');
                            var tr40 = 2 * (isNaN(this.getDataAtRowProp(row, 'r40')) ? 0 : this.getDataAtRowProp(row, 'r40'));
                            var oog20 = isNaN(this.getDataAtRowProp(row, 'oog20')) ? 0 : this.getDataAtRowProp(row, 'oog20');
                            var oog40 = isNaN(this.getDataAtRowProp(row, 'oog40')) ? 0 : this.getDataAtRowProp(row, 'oog40');
                            var toog40 = 2 * (isNaN(this.getDataAtRowProp(row, 'oog40')) ? 0 : this.getDataAtRowProp(row, 'oog40'));
                            var ri20 = isNaN(this.getDataAtRowProp(row, 'ri20')) ? 0 : this.getDataAtRowProp(row, 'ri20');
                            var ri40 = isNaN(this.getDataAtRowProp(row, 'ri40')) ? 0 : this.getDataAtRowProp(row, 'ri40');
                            var tri40 = 2 * (isNaN(this.getDataAtRowProp(row, 'ri40')) ? 0 : this.getDataAtRowProp(row, 'ri40'));

                            var im5_20 = isNaN(this.getDataAtRowProp(row, 'im51_20')) ? 0 : this.getDataAtRowProp(row, 'im51_20');
                            var im5_40 = isNaN(this.getDataAtRowProp(row, 'im51_40')) ? 0 : this.getDataAtRowProp(row, 'im51_40');
                            var tim5_40 = 2 * (isNaN(this.getDataAtRowProp(row, 'im51_40')) ? 0 : this.getDataAtRowProp(row, 'im51_40'));
                            var flexi_20 = isNaN(this.getDataAtRowProp(row, 'flexi20')) ? 0 : this.getDataAtRowProp(row, 'flexi20');
                            var flexi_40 = isNaN(this.getDataAtRowProp(row, 'flexi40')) ? 0 : this.getDataAtRowProp(row, 'flexi40');
                            var tflexi_40 = 2 * (isNaN(this.getDataAtRowProp(row, 'flexi40')) ? 0 : this.getDataAtRowProp(row, 'flexi40'));
                            var oogsl = 1 * (isNaN(this.getDataAtRowProp(row, 'oogsl')) ? 0 : this.getDataAtRowProp(row, 'oogsl'));
                            var Total = m20 + tm40 + tm45 + d20 + td40 + td45 + r20 + tr40 + oog20 + toog40 + ri20 + tri40 + oogsl + tim5_40 + tflexi_40 + im5_20 + flexi_20;
                            var totCont = m20 + m40 + m45 + d20 + r20 + oog20 + ri20 + ri40 + oogsl;
                            var total20 = m20 + d20 + r20 + oog20 + ri20;
                            var total40 = m40 + m45 + d40 + d45 + r40 + oog40 + ri40;
                            var totempty = m20 + m40 + m45;
                            var totladen = m20 + m40 + m45 + d20 + d40 + d45 + r20 + r40 + oog20 + oog40 + oogsl;
                            var totoogsl = oogsl;
                            // this.setDataAtCell(row, 30, Total);
                            this.setDataAtRowProp(rownum, 'totTues', Total, '');

                            // $scope.bookingRequest.tm20 = getTm20(m20)

                            pasteTotal += Total;
                            pasteCont += totCont;
                            pastetotal20 += total20;
                            pastetotal40 += total40;
                            pastetotempty += totempty;
                            pastetotladen += totladen;
                            pastetoogsl += totoogsl;

                            $scope.totals = pasteTotal;
                            $scope.twenty = pastetotal20;
                            $scope.fourty = pastetotal40;
                            $scope.laden = pastetotladen;
                            $scope.mdcont = pastetotempty;
                            $scope.totcont = pasteCont;

                            $scope.toogsl = pastetoogsl;

                            $scope.bookingRequest.tm20 = getpasteTm20('m20');
                            $scope.bookingRequest.tm40 = getpasteTm20('m40');
                            $scope.bookingRequest.tm45 = getpasteTm20('m45');
                            $scope.bookingRequest.td20 = getpasteTm20('d20');
                            $scope.bookingRequest.td40 = getpasteTm20('d40');
                            $scope.bookingRequest.td45 = getpasteTm20('d45');
                            $scope.bookingRequest.tr20 = getpasteTm20('r20');
                            $scope.bookingRequest.tr40 = getpasteTm20('r40');
                            $scope.bookingRequest.toogsl = getpasteTm20('oogsl');

                        }

                    }
                    function getpasteTm20(m20) {
                        var sum = 0;
                        angular.forEach(myData, function(dat, key) {
                            sum = sum + dat[m20];
                        });
                        return sum;
                    }
                    if (source === 'loadData') {
                        return;

                    } else {
                        var rownum = change[0][0];

                        var oogsl = bookingHandson.getDataAtRowProp(rownum, 'oogsl');
                        var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                        var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                        var special = bookingHandson.getDataAtRowProp(rownum, 'special');
                        if(special!='HALF HEIGHT'  &&  special!='OVERWEIGHT UNITS' &&  special!='DAMAGED UNIT' && special!='REEFER+OOG'){
                        if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)) {
                            if (change[0][1] == 'oogsl') {

                                if (oogsl != 0) {

                                    bookingHandson.setDataAtRowProp(rownum, 'oogsl', 0, 'loadData');
                                    logger.logError("Please enter values for OOG20 and OOG40");
                                    return false;
                                } else {
                                    $scope.bookingRequest.toogsl = getTm20('oogsl');
                                }
                            }

                        } else {
                            if (change[0][1] == 'oogsl') {
                                $scope.bookingRequest.toogsl = getTm20('oogsl');
                            }
                        }
                        }
                        if (change[0][1] == 'm20') {
                            $scope.bookingRequest.tm20 = getTm20('m20');
                        }

                        if (change[0][1] == 'm40') {
                            $scope.bookingRequest.tm40 = getTm20('m40');
                        }

                        if (change[0][1] == 'm45') {
                            $scope.bookingRequest.tm45 = getTm20('m45');
                        }

                        if (change[0][1] == 'd20') {
                            $scope.bookingRequest.td20 = getTm20('d20');
                        }

                        if (change[0][1] == 'd40') {
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                            var tDi40 = D40 + D45;
                            if (DH40 > tDi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'dh40', 0, 'loadData');
                                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.td40 = getTm20('d40');
                            }
                            
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                            var tD4045 = D40 + D45;
                            if (DI40 > tD4045) {
                                bookingHandson.setDataAtRowProp(rownum, 'di40', 0);
                                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdi40 = getTm20('di40');
                            }
                        }

                        if (change[0][1] == 'd45') {
                            $scope.bookingRequest.td45 = getTm20('d45');
                        }

                        if (change[0][1] == 'r20') {
                            $scope.bookingRequest.tr20 = getTm20('r20');
                        }

                        if (change[0][1] == 'r40') {
                            $scope.bookingRequest.tr40 = getTm20('r40');
                        }
                        if (change[0][1] == 'oog20') {
                            $scope.bookingRequest.toog20 = getTm20('oog20');
                        }
                        if (change[0][1] == 'oog40') {
                            $scope.bookingRequest.toog40 = getTm20('oog40');
                        }
                        if (change[0][1] == 'ri20') {
                            $scope.bookingRequest.tri20 = getTm20('ri20');
                        }
                        if (change[0][1] == 'ri40') {
                            $scope.bookingRequest.tri40 = getTm20('ri40');
                        }
                        if (change[0][1] == 'flexi20') {
                            $scope.bookingRequest.tflexi20 = getTm20('flexi20');
                        }
                        if (change[0][1] == 'flexi40') {
                            $scope.bookingRequest.tflexi40 = getTm20('flexi40');
                        }
                        if (change[0][1] == 'im51_20') {
                            $scope.bookingRequest.tim51_20 = getTm20('im51_20');
                        }
                        if (change[0][1] == 'im51_40') {
                            $scope.bookingRequest.tim51_40 = getTm20('im51_40');
                        }

                        if (change[0][1] == 'mh40') {

                            var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                            var M45 = bookingHandson.getDataAtRowProp(rownum, 'm45');
                            var MH40 = bookingHandson.getDataAtRowProp(rownum, 'mh40');
                            ;
                            var tmi40 = M40 + M45;
                            if (MH40 > tmi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'mh40', 0, 'loadData');
                                logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                            } else {
                                $scope.bookingRequest.tmh40 = getTm20('mh40');
                            }
                        }

                        if (change[0][1] == 'slotShortName') {
                            var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', slot, 'loadData');

                        }

//                        if (change[0][1] == 'pod') {
//
//                            var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
//                            var podValue = pod.split('-');
//
//                            bookingHandson.setDataAtRowProp(rownum, 'fpod', podValue[1], 'loadData');
//                            if(podValue[1].indexOf("JEA")>=0){
//                                bookingHandson.setCellMeta(change[0][0], 2, 'readOnly', false);    
//                            }if(podValue[1].indexOf("JEA")==-1 && isAgent ){
//                                bookingHandson.setCellMeta(change[0][0], 2, 'readOnly', true);
//                            }
//                            
////                            bookingHandson.render()
//                        }

                        if (change[0][1] == 'dh40') {

                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                            ;
                            var tDi40 = D40 + D45;
                            if (DH40 > tDi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'dh40', 0);
                                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdh40 = getTm20('dh40');
                            }
                        }
                        if (change[0][1] == 'rh40') {

                            var RH40 = bookingHandson.getDataAtRowProp(rownum, 'rh40');
                            var R4O = bookingHandson.getDataAtRowProp(rownum, 'r40');

                            if (RH40 > R4O) {

                                bookingHandson.setDataAtRowProp(rownum, 'rh40', 0);
                                logger.logError("RH40 value should be less than or equal to R4O!");
                            } else {
                                $scope.bookingRequest.trh40 = getTm20('rh40');
                            }
                        }
                        if (change[0][1] == 'di20') {

                            var DI20 = bookingHandson.getDataAtRowProp(rownum, 'di20');
                            var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                            if (DI20 > D20) {
                                bookingHandson.setDataAtRowProp(rownum, 'di20', 0);
                                logger.logError("DI20 value should be less than or equal to D20!");
                            } else {
                                $scope.bookingRequest.tdi20 = getTm20('di20');
                            }
                        }

                        if (change[0][1] == 'di40') {

                            var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var tD4045 = D40 + D45;
                            if (DI40 > tD4045) {
                                bookingHandson.setDataAtRowProp(rownum, 'di40', 0);
                                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdi40 = getTm20('di40');
                            }
                        }

                        /* New Validation added */

                        if (change[0][1] == 'di45') {

                            var DI45 = bookingHandson.getDataAtRowProp(rownum, 'di45');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var tD45 = D45;
                            if (DI45 > tD45) {
                                bookingHandson.setDataAtRowProp(rownum, 'di45', 0, 'loadData');
                                logger.logError("DI45 value should be less than or equal to D45!");
                            } else {
                                $scope.bookingRequest.tDI45 = getTm20('di45');
                            }
                        }

                        if (change[0][1] == 'odo20') {

                            var ODO20 = bookingHandson.getDataAtRowProp(rownum, 'odo20');
                            var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                            if (ODO20 > D20) {
                                bookingHandson.setDataAtRowProp(rownum, 'odo20', 0);
                                logger.logError("ODO20 value should be less than or equal to D20!");
                            } else {
                                $scope.bookingRequest.todo20 = getTm20('odo20');
                            }
                        }

                        if (change[0][1] == 'odo40') {

                            var ODO40 = bookingHandson.getDataAtRowProp(rownum, 'odo40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            if (ODO40 > D40) {
                                bookingHandson.setDataAtRowProp(rownum, 'odo40', 0);
                                logger.logError("ODO40 value should be less than or equal to D40!");
                            } else {
                                $scope.bookingRequest.todo40 = getTm20('odo40');
                            }
                        }

                        if (change[0][1] == 'oogi20') {

                            var OOGI20 = bookingHandson.getDataAtRowProp(rownum, 'oogi20');
                            var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                            if (OOGI20 > OOG20) {
                                bookingHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                                logger.logError("OOGI20 value should be less than or equal to OOG20!");
                            } else {
                                $scope.bookingRequest.toogi20 = getTm20('oogi20');
                            }
                        }

                        if (change[0][1] == 'oogi40') {

                            var OOGI40 = bookingHandson.getDataAtRowProp(rownum, 'oogi40');
                            var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                            if (OOGI40 > OOG40) {
                                bookingHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                                logger.logError("OOGI40 value should be less than or equal to OOG40!");
                            } else {
                                $scope.bookingRequest.toogi40 = getTm20('oogi40');
                            }
                        }

                        if (change[0][1] == 'mi20') {

                            var MI20 = bookingHandson.getDataAtRowProp(rownum, 'mi20');
                            var M20 = bookingHandson.getDataAtRowProp(rownum, 'm20');
                            if (MI20 > M20) {
                                bookingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'loadData');
                                logger.logError("MI20 value should be less than or equal to M20!");
                            } else {
                                $scope.bookingRequest.tmi20 = getTm20('mi20');
                            }
                        }

                        if (change[0][1] == 'slotShortName') {
                            var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', slot, 'loadData');

                        }

                        if (change[0][1] == 'mi40') {

                            var MI40 = bookingHandson.getDataAtRowProp(rownum, 'mi40');
                            var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                            if (MI40 > M40) {
                                bookingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'loadData');
                                logger.logError("MI40 value should be less than or equal to M40!");
                            } else {
                                $scope.bookingRequest.tmi40 = getTm20('mi40');
                            }
                        }
                        if (change[0][1] == 'mlo') {

                            var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                            var tempSlot= bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            var tempSubSlot= bookingHandson.getDataAtRowProp(rownum, 'subslotShortName');
                            if(utilsService.isUndefinedOrNull(tempSlot) || utilsService.isUndefinedOrNull(tempSubSlot)){
                                bookingHandson.setDataAtRowProp(rownum, 'slotShortName', 'MARSALINER', 'loadData');
                                bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', 'MARSALINER', 'loadData');    
                            }
                            
                            bookingHandson.setDataAtRowProp(rownum, 'invoiceToShort', '', 'loadData');
                            
                            var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');

                            if ((ml == 'HAP' || ml == 'HAPAGDXB') && slot == 'MARSALINER') {
                                logger.logError("Please enter value in WO column, If not yet announced, enter TBA.!");
                            }
                        }

                        if (change[0][1] == 'pol' || change[0][1] == 'pod') {
                            var voyageId = sharedProperties.getObject();
                            var seqofpod, seqofpol;
                            var pol = bookingHandson.getDataAtRowProp(rownum, 'pol');
                            var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
                            seqofpol = pol.split('-');
                            if (!utilsService.isUndefinedOrNull(pod)) {
                                seqofpod = pod.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pol)) {
                                seqofpol = pol.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                                if (Number(seqofpol[0]) > Number(seqofpod[0])) {
                                    logger.logError("POD SEQ should be greater than POL SEQ!");
                                }
                                if ((pol == pod)) {
                                    if(Number(seqofpol[0]) != Number(seqofpod[0]) && special=='ROB' ){
                                        ////allowing same port with diff seq for this special ROB
                                    }else{
                                        logger.logError("POL and POD values should be different!");                                        
                                    }
                                }
                                if (seqofpod[1] == undefined) {
                                    logger.logError("Please select a valid pod.");
                                }
                                if (seqofpol[1] == undefined) {
                                    logger.logError("Please select a valid pol.");
                                }
                            }

                            if (pol != "" && pod != "" && pol != undefined && pod != undefined) {
                                var url = 'booking/request/fetchvesselcapacity?pol=' + pol + '&pod=' + pod + '&voyageId=' + voyageId;

                            }

                        }

                        var rlen = bookingHandson.countRows();
                        /*
                         * $("#bookingRequestHandson").handsontable("setCellReadOnly",
                         * rlen, 9);
                         */
                        var a = 0, total = 0, weight = 0, w = 0, toogsl = 0;
                        var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
                        // var colIndex=rownum;
                        bookingsplitteus = [];
                        if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || change[0][1] == 'weight' || change[0][1] == 'oogsl' || change[0][1] == 'flexi20' || change[0][1] == 'flexi40' || change[0][1] == 'im51_20' || change[0][1] == 'im51_40') {
                            for ( var colIndex = 0; colIndex < rlen; colIndex++) {
                                a = 0;
                                w = 0;

                                if (rownum == colIndex) {
                                    a = bookingTotalService.getBookingTotalTues(bookingHandson, colIndex);
                                    bookingHandson.setDataAtRowProp(rownum, 'totTues', a, 'loadData')
                                    console.log("the vale of i " + a)
                                }

                                var fulltotal = bookingTotalService.getFullTotal(bookingHandson, colIndex);
                                w = bookingTotalService.getRowWeight(bookingHandson, colIndex);
                                tw = bookingTotalService.getRowTotal20Weight(bookingHandson, colIndex);
                                fw = bookingTotalService.getRowTotal40Weight(bookingHandson, colIndex);
                                ld = bookingTotalService.getLoadingWeight(bookingHandson, colIndex);
                                md = bookingTotalService.getEmptyContainers(bookingHandson, colIndex);

                                total += fulltotal;
                                weight += w;
                                twenty += tw;
                                fourty += fw;
                                laden += ld;
                                mdcont += md;
                                totcont += cont;
                                $scope.toogsl = toogsl;

                                $scope.totals = total;
                                $scope.weight = weight;
                                $scope.twenty = twenty;
                                $scope.fourty = fourty;
                                $scope.laden = laden;
                                $scope.mdcont = mdcont;
                                $scope.totcont = totcont;
                                $scope.$digest();

                                $scope.bookingRequest.tm20 = getTm20('m20');
                                $scope.bookingRequest.tm40 = getTm20('m40');
                                $scope.bookingRequest.tm45 = getTm20('m45');
                                $scope.bookingRequest.td20 = getTm20('d20');
                                $scope.bookingRequest.td40 = getTm20('d40');
                                $scope.bookingRequest.td45 = getTm20('d45');
                                $scope.bookingRequest.tr20 = getTm20('r20');
                                $scope.bookingRequest.tr40 = getTm20('r40');
                                $scope.bookingRequest.toog20 = getTm20('oog20');
                                $scope.bookingRequest.toog40 = getTm20('oog40');
                                $scope.bookingRequest.toogsl = getTm20('oogsl');
                                $scope.bookingRequest.tri20 = getTm20('ri20');
                                $scope.bookingRequest.tri40 = getTm20('ri40');
                                $scope.bookingRequest.tmh40 = getTm20('mh40');
                                $scope.bookingRequest.tdh40 = getTm20('dh40');
                                $scope.bookingRequest.trh40 = getTm20('rh40');
                                $scope.bookingRequest.tdi20 = getTm20('di20');
                                $scope.bookingRequest.tdi40 = getTm20('di40');

                                $scope.bookingRequest.tdi45 = getTm20('di45');

                                $scope.bookingRequest.tmi20 = getTm20('mi20');
                                $scope.bookingRequest.tmi40 = getTm20('mi40');

                                $scope.bookingRequest.todo20 = getTm20('odo20');
                                $scope.bookingRequest.todo40 = getTm20('odo40');

                                $scope.bookingRequest.toogi20 = getTm20('oogi20');
                                $scope.bookingRequest.toogi40 = getTm20('oogi40');

                                $scope.bookingRequest.tflexi20 = getTm20('flexi20');
                                $scope.bookingRequest.tflexi40 = getTm20('flexi40');
                                $scope.bookingRequest.tim51_20 = getTm20('im51_20');
                                $scope.bookingRequest.tim51_40 = getTm20('im51_40');

                                if (bookingsplitteus.length == 0) {

                                    var jsonbookspl = {
                                        slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName'),
                                        total : fulltotal,
                                        weight : w
                                    }
                                    bookingsplitteus.push(jsonbookspl);

                                } else if (bookingsplitteus.length > 0 && bookingHandson.getDataAtRowProp(colIndex, 'slotShortName') != '' && bookingHandson.getDataAtRowProp(colIndex, 'slotShortName') != undefined) {
                                    var obj = [];
                                    obj = $filter('filter')(bookingsplitteus, {
                                        slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName')
                                    });

                                    if (obj != undefined && obj.length > 0) {
                                        var weightspli = w;
                                        var removearr = [];
                                        removearr = bookingsplitteus.filter(function(el) {
                                            return el.slot == bookingHandson.getDataAtRowProp(colIndex, 'slotShortName');
                                        });
                                        var totalspli;
                                        if (removearr.length > 0) {
                                            totalspli = removearr[0].total + fulltotal;
                                            weightspli = removearr[0].weight + weightspli;
                                        }
                                        removearr = bookingsplitteus.filter(function(el) {
                                            return el.slot != bookingHandson.getDataAtRowProp(colIndex, 'slotShortName');
                                        });
                                        var jsonbookspl = {
                                            slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName'),
                                            total : totalspli,
                                            weight : weightspli
                                        }
                                        removearr.push(jsonbookspl);
                                        bookingsplitteus = removearr;
                                    } else {
                                        var jsonbookspl = {
                                            slot : bookingHandson.getDataAtRowProp(colIndex, 'slotShortName'),
                                            total : fulltotal,
                                            weight : w
                                        }
                                        bookingsplitteus.push(jsonbookspl);
                                    }
                                }
                            }
                        }

                        if ($scope.totals != 0) {

                            var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                            var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                            var teus = $scope.totals;

                            copycustomerarray.customer = ml;
                            copycustomerarray.weight = wt;
                            copycustomerarray.tues = teus;

                            customerarray.push(copycustomerarray);
                            // $scope.fetchOnChangePriority(customerarray);

                            copyslotarray.slot = slot;
                            copyslotarray.weight = wt;
                            copyslotarray.tues = teus;

                            slotarray.push(copyslotarray);
                            // $scope.fetchOnChangeSlot(slotarray,
                            // bookingsplitteus);

                            var data = $scope.allocationList;

                            $scope.allocationList = [];
                            $scope.allocationList = data;

                        }
                    }
                },
                afterRender : function() {
                    $scope.graph(bookingHandson);

                }

            });
        }

        ///////////context menu delete call////////////////
        $scope.contextDelete = function(index,amount){
            var isDefault = false;
            var dataVal = angular.copy(bookingHandson.getData());
            ngDialog.openConfirm().then(function() {
                if (dataVal[index].bookingDetailId != "" && dataVal[index].bookingDetailId != undefined) {
            if (dataVal[index].approvedBy != 'Y') {
                var bookingDetailId = dataVal[index].bookingDetailId;
                var BookingRequestResultBean = {
                    "bookingDetailId" : bookingDetailId,
                    "bookingReqId" : $scope.bookingReqId
                }
                var url = 'booking/request/checkTranshipmentBookingExsists?bookingReqDtlId=' + bookingDetailId;
                $http.post(url).success(function(data) {
                    if (data == true) {
                        var message = "Next level Transhipment Booking is available, can't delete this Booking Request";
                        $scope.openNgConform(message);
                    } else {
                        var deleteurl = 'booking/request/deleteBookingRequest';
                        $http.post(deleteurl, BookingRequestResultBean).success(function(result) {
                            console.log(result);
                            if (result) {
                                bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                                dataVal.splice(index, amount);
                                bookingHandson.loadData(dataVal);
                                isDefault = true;
                                if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                    $scope.bookingRequest.bookingRequestNo = '';
                                }
                                logger.logSuccess("Booking Request Deleted successfully");
                                // For Hit the onchange while
                                // deleted row
                                $scope.reloadGrid();
                            } else {
                                logger.logError("Booking Request Not Deleted");
                            }
                        });
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                var message = "Next level Transhipment Booking Or Loading is available, can't delete this Booking Request";
                $scope.openNgConform(message);
                bookingHandson.loadData(dataVal);
            }
                } else {
                    bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                    dataVal.splice(index, amount);
                    bookingHandson.loadData(dataVal);
                    if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                        $scope.bookingRequest.bookingRequestNo = '';
                    }
                }
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
                bookingHandson.loadData(dataVal);
            });
            return isDefault
        }
///////////context menu delete call end////////////////
        
        ///////////bulk delete call////////////
        $scope.alertMessage = function(index, amount) {
            var dataVal = angular.copy(bookingHandson.getData());
            var isDefault = false;
            // For Single Delete
            debugger;
            if (amount === 1) {
                ngDialog.openConfirm().then(function() {
                    if (dataVal != undefined) {
                        debugger;
                        for(var c=dataVal.length-1;c>=0;c--){
                            (function(c) {
                            if(dataVal[c].defaultcheckBoxId==true){
                                index=c;    
                        if (dataVal[c].bookingDetailId != "" && dataVal[c].bookingDetailId != undefined) {
                            if (dataVal[c].approvedBy != 'Y') {
                                var bookingDetailId = dataVal[c].bookingDetailId;
                                var BookingRequestResultBean = {
                                    "bookingDetailId" : bookingDetailId,
                                    "bookingReqId" : $scope.bookingReqId
                                }
                                var url = 'booking/request/checkTranshipmentBookingExsists?bookingReqDtlId=' + bookingDetailId;
                                $http.post(url).success(function(data) {
                                    if (data == true) {
                                        var message = "Next level Transhipment Booking is available, can't delete this Booking Request";
                                        $scope.openNgConform(message);
                                    } else {
                                        var deleteurl = 'booking/request/deleteBookingRequest';
                                        $http.post(deleteurl, BookingRequestResultBean).success(function(result) {
                                            console.log(result);
                                            if (result) {
                                                bookingTotalService.clearDeleteRecords(bookingHandson, c, amount);
                                                dataVal.splice(index,1);
                                                bookingHandson.loadData(dataVal);
                                                if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                                    $scope.bookingRequest.bookingRequestNo = '';
                                                }
                                                logger.logSuccess("Booking Request Deleted successfully");
                                                // For Hit the onchange while
                                                // deleted row
                                                $scope.reloadGrid();
                                            } else {
                                                logger.logError("Booking Request Not Deleted");
                                            }
                                        });
                                    }
                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                            } else {
                                var message = "Next level Transhipment Booking Or Loading is available, can't delete this Booking Request";
                                $scope.openNgConform(message);
                            }
                        } else {
                            bookingTotalService.clearDeleteRecords(bookingHandson, c, amount);
                            dataVal.splice(c, amount);
                            bookingHandson.loadData(dataVal);
                            if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                $scope.bookingRequest.bookingRequestNo = '';
                            }
                        }

                    }
                            })(c);      
                }}

                }, function(reason) {
                    console.log('Modal promise rejected. Reason: ', reason);
                    bookingHandson.loadData(dataVal);
                });
            }
            // For Multi Delete
            else {
                var deleteList = bookingTotalService.deleteBookingRequest(bookingHandson, index, amount);
                if (deleteList.length > 0) {
                    var objWholeData = {
                        'bookingRequestHeader' : $scope.bookingRequest,
                        'bookingRequest' : deleteList
                    };
                    ngDialog.openConfirm().then(function() {
                        if (dataVal != undefined) {
                            var deleteurl = 'booking/request/deleteAllBookingRequest';
                            $http.post(deleteurl, objWholeData).success(function(result) {
                                console.log(result);
                                if (result.success) {
                                    if (result.bookingRequest.length === 0) {
                                        bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                                        dataVal.splice(index, amount);
                                        bookingHandson.loadData(dataVal);
                                        if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                            $scope.bookingRequest.bookingRequestNo = '';
                                        }
                                    } else {
                                        for ( var h = 0; h < result.bookingRequest.length; h++) {
                                            var obj = result.bookingRequest[h];
                                            var selectedItem = $filter('filter')(dataVal, {
                                                mlo : obj.mlo
                                            }, true)[0];
                                            var index = dataVal.indexOf(selectedItem);
                                            if (index != -1) {
                                                bookingTotalService.clearDeleteRecords(bookingHandson, index, 1);
                                                dataVal.splice(index, 1);
                                            }
                                        }
                                        if (result.transMloList.length > 0) {
                                            var message = "Next level Transhipment Booking is available, can't delete these Booking Request(s)";
                                            message += result.transMloList;
                                            $scope.openNgConform(message);
                                        }
                                        bookingHandson.loadData(dataVal);
                                    }
                                    logger.logSuccess("Booking Request Deleted successfully");
                                    $scope.reloadGrid();
                                } else {
                                    logger.logError("Booking Request Not Deleted");
                                    bookingHandson.loadData(dataVal);
                                }
                            });
                        }

                    }, function(reason) {
                        console.log('Modal promise rejected. Reason: ', reason);
                        bookingHandson.loadData(dataVal);
                    });
                } else {
                    var message = "Please Select the Booking which is not loaded.";
                    $scope.openNgConform(message);
                    bookingHandson.loadData(dataVal);
                }
            }
            return isDefault;
        }
        ///////////bulk delete end/////////////////////
        
        $scope.reloadGrid = function() {
            var rlen = bookingHandson.countRows();
            var m20 = isNaN(bookingHandson.getDataAtCell(rlen - 1, 7)) ? 0 : bookingHandson.getDataAtCell(rlen - 1, 7);
            if (m20 == null) {
                bookingHandson.setDataAtCell(rlen - 1, 7, 0, 'edit');
            } else {
                bookingHandson.setDataAtCell(rlen - 1, 7, m20, 'edit');
            }
        }

        $scope.openNgConform = function(message) {
            $scope.view = message;
            ngDialog.openConfirm({
                template : 'quotation',
                scope : $scope
            }).then(function(value) {
            });
        }

        function getTm20(m20) {
            var sum = 0;
            angular.forEach(bookingHandson.getData(), function(dat, key) {
                sum = sum + dat[m20];
            });
            return sum;
        }

        $scope.fetchOnChangePriority = function(customerarray) {
            for ( var i = 0; i < customerarray.length; i++) {
                angular.forEach($scope.priorityList, function(value, key) {
                    if (value.customer == customerarray[i].customer) {

                        if (customerarray[i].tues > value.slotallocteus) {
                            value.priorityutilteus = customerarray[i].tues;
                            value.priorityutilweight = customerarray[i].weight;

                            var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                            var newnumber = totalPercentage.toFixed(parseInt(2));
                            if (newnumber != 0 && newnumber != 'NaN') {
                                value.priorityutilpercentage = newnumber + '%';
                            } else {
                                value.priorityutilpercentage = 0;
                            }

                        } else {
                            value.priorityutilteus = '';
                            value.priorityutilweight = '';
                        }
                    }

                });
            }

        }

        $scope.fetchOnChangePriorityWeight = function(customerarray) {
            for ( var i = 0; i < customerarray.length; i++) {
                angular.forEach($scope.priorityList, function(value, key) {
                    if (value.customer == customerarray[i].customer) {

                        if (customerarray[i].tues > value.slotallocteus) {

                            value.priorityutilteus = customerarray[i].tues;
                            value.priorityutilweight = customerarray[i].weight;

                            var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                            var newnumber = totalPercentage.toFixed(parseInt(2));
                            if (newnumber != 0 && newnumber != 'NaN') {
                                value.priorityutilpercentage = newnumber + '%';
                            } else {
                                value.priorityutilpercentage = 0;
                            }

                        } else {
                            value.priorityutilteus = '';
                            value.priorityutilweight = '';
                        }
                    }

                });
            }
        }

        $scope.fetchOnChangeSlot = function(slotarray, bookingsplitteus) {
            var totalUtil = 0;
            for ( var i = 0; i < bookingsplitteus.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    if (value.slotName == bookingsplitteus[i].slot) {

                        $scope.allocationList[key].slotutilteus = bookingsplitteus[i].total;
                        value.slotutilteus = bookingsplitteus[i].total;
                        $scope.allocationList[key].slotutilweight = bookingsplitteus[i].weight;

                        totalUtil += value.slotutilteus;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.slotutilpercentage = newnumber + '%';
                        } else {
                            value.slotutilpercentage = 0;
                        }

                        // weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }
                    }
                    if (value.slotName == 'MARSALINER') {
                    }
                });
                if ($scope.totals > 0) {
                    $scope.totalutilized = $scope.totals;
                } else {
                    $scope.totalutilized = 0;
                }
            }
        }

        $scope.fetchOnChangeSlotWeight = function(slotarray) {
            var totalUtil = 0;
            for ( var i = 0; i < slotarray.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    if (value.slotName == slotarray[i].slot) {
                        value.slotutilteus = slotarray[i].tues;
                        value.slotutilweight = slotarray[i].weight;

                        totalUtil += value.slotutilteus;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.slotutilpercentage = newnumber + '%';
                        } else {
                            value.slotutilpercentage = 0;
                        }
                        // weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }
                    }
                });
                if ($scope.totals > 0) {
                    $scope.totalutilized = $scope.totals;
                } else {
                    $scope.totalutilized = 0;
                }
            }
        }

        $("#addRow").click(function(e) {
            var gtdata = bookingHandson.getData();
            bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
            bookingHandson.render()
        });

        $("#deleteRow").click(function() {
            var $container = $("#bookingRequestHandson");
            var data = bookingHandson.getData();
            var count=0;
            var tmpDelete ='';
            var startIndex = 0;
            if (data.length > 1) {
                var obj = $filter('filter')(data, {
                    defaultcheckBoxId : true
                },true);
                
                if(obj!=undefined && obj.length>0){
                    return $scope.alertMessage(obj.length, 1);
                }
                
//                for(var c=data.length-1;c>=0;c--){
//                    if(data[c].defaultcheckBoxId==true){
////                        if(count == 0){
////                            startIndex = c;
////                        }
//                        bookingHandson.alter('remove_row',c );
//                        count++;
//                       
////                        if(tmpDelete==''){
////                            tmpDelete=c;
////                        }else{
////                            tmpDelete=tmpDelete+','+c;
////                        }
//                    }
//                }
//                bookingHandson.alter('remove_row',tmpDelete );
            }
           
           // bookingHandson.alter('remove_row',startIndex,2 );
            if(count<1){
                logger.logError("Please select the rows to be deleted");
            }
        });

        var objWholeData = {};
        $scope.purchaseQuoteExistls=[];
        $scope.saveBooking = function(bookingRequestForm, bookingRequest) {
            var isValid = true;
            var warningMsg = "";
            var errorPropMsg = {};
//            var detailList = bookingHandson.getData();
//            console.log(detailList);
//            var selectedMlo = $filter('filter')(detailList, {
//                mlo : ""
//            }, true);         
//            var isMlo = false;
//            if (selectedMlo != undefined) {
//                isMlo = detailList.length == selectedMlo.length ? true : false
//            }
//            if (isMlo || utilsService.isUndefinedOrNull(detailList[0].pol) || utilsService.isUndefinedOrNull(detailList[0].pod) && utilsService.isUndefinedOrNull(detailList[0].slotShortName) && utilsService.isUndefinedOrNull(detailList[0].totTues) && utilsService.isUndefinedOrNull(detailList[0].stackCode)) {
//                warningMsg = "<li>Please create a Booking!</li>";
//                isValid = false;
//            }
            
            var allGridData = bookingHandson.getData();
            var detailList = [];
            
            for (var i = 0; i < allGridData.length; i++) {
                var row = allGridData[i];
                
                // Check if the user actually entered ANY data in this row
                var hasMlo = row.mlo != null && String(row.mlo).trim() !== '';
                var hasPod = row.pod != null && String(row.pod).trim() !== '';
                var hasTeus = row.totTues != null && row.totTues > 0;
                var hasWeight = row.weight != null && row.weight > 0;
                
                // If the row has ANY of these, the user interacted with it.
                if (hasMlo || hasPod || hasTeus || hasWeight) {
                    row.originalRowIndex = i + 1; // Remember the actual UI row number for errors
                    detailList.push(row);
                }
            }

            if (detailList.length === 0) {
                warningMsg = "<li>Please create at least one valid Booking!</li>";
                isValid = false;
            }

            for ( var objVoyage in detailList) {
                var mlo = detailList[objVoyage].mlo;
                var pol = detailList[objVoyage].pol;
                var pod = detailList[objVoyage].pod;
                var slot = detailList[objVoyage].slotShortName;
                var subSlot = detailList[objVoyage].subslotShortName;
                var total = detailList[objVoyage].totTues;
                var wo = detailList[objVoyage].wo;
                var oog20 = detailList[objVoyage].oog20;
                var oog40 = detailList[objVoyage].oog40;
                var oogsl = detailList[objVoyage].oogsl;
                var weight = detailList[objVoyage].weight;
                var stack = detailList[objVoyage].stackCode;
                var special = detailList[objVoyage].special;
                var shipment = detailList[objVoyage].shipment;
                var fpod = detailList[objVoyage].fpod;
                var rowNum = "Row " + detailList[objVoyage].originalRowIndex + " :";
                var errorArr = [];
                
                // STRICT MANDATORY CHECKS
                if (utilsService.isUndefinedOrNull(pod) || String(pod).trim() === '') {
                    errorArr.push("Please select POD");
                    isValid = false;
                }
                if (utilsService.isUndefinedOrNull(mlo) || String(mlo).trim() === '') {
                    errorArr.push("Please select MLO");
                    isValid = false;
                }
                var modeOfBooking = detailList[objVoyage].modeOfBooking;
                var m20 = detailList[objVoyage].m20!=undefined && detailList[objVoyage].m20!=null ? detailList[objVoyage].m20 : 0;
                var m40 = detailList[objVoyage].m40!=undefined && detailList[objVoyage].m40!=null ? detailList[objVoyage].m40 : 0;
                var m45 = detailList[objVoyage].m45!=undefined && detailList[objVoyage].m45!=null ? detailList[objVoyage].m45 : 0;
                var d20 = detailList[objVoyage].d20!=undefined && detailList[objVoyage].d20!=null ? detailList[objVoyage].d20 : 0;
                var d40 = detailList[objVoyage].d40!=undefined && detailList[objVoyage].d40!=null ? detailList[objVoyage].d40 : 0;
                var d45 = detailList[objVoyage].d45!=undefined && detailList[objVoyage].d45!=null ? detailList[objVoyage].d45 : 0;
                var r20 = detailList[objVoyage].r20!=undefined && detailList[objVoyage].r20!=null ? detailList[objVoyage].r20 : 0;
                var r40 = detailList[objVoyage].r40!=undefined && detailList[objVoyage].r40!=null ? detailList[objVoyage].r40 : 0;
                var oog20 = detailList[objVoyage].oog20!=undefined && detailList[objVoyage].oog20!=null ? detailList[objVoyage].oog20 : 0;
                var oog40 = detailList[objVoyage].oog40!=undefined && detailList[objVoyage].oog40!=null ? detailList[objVoyage].oog40 : 0;
                var flexi20 = detailList[objVoyage].flexi20!=undefined && detailList[objVoyage].flexi20!=null ? detailList[objVoyage].flexi20 : 0;
                var flexi40 = detailList[objVoyage].flexi40!=undefined && detailList[objVoyage].flexi40!=null ? detailList[objVoyage].flexi40 : 0;
                var ri20 = detailList[objVoyage].ri20!=undefined && detailList[objVoyage].ri20!=null ? detailList[objVoyage].ri20 : 0;
                var ri40 = detailList[objVoyage].ri40!=undefined && detailList[objVoyage].ri40!=null ? detailList[objVoyage].ri40 : 0;
                var im51_20 = detailList[objVoyage].im51_20!=undefined && detailList[objVoyage].im51_20!=null ? detailList[objVoyage].im51_20 : 0;
                var im51_40 = detailList[objVoyage].im51_40!=undefined && detailList[objVoyage].im51_40!=null ? detailList[objVoyage].im51_40 : 0;
                var invoiceTo = detailList[objVoyage].invoiceToShort;
             // --- HIGHLIGHT: ADDED PAYER TYPE & EMAIL VARIABLES ---
                var payerType = detailList[objVoyage].payerType;
                var payerEmail = detailList[objVoyage].payerEmail;
                // -----------------------------------------------------
                
//                var rowNum = "Row " + (Number(objVoyage) + 1) + " :";
//                var errorArr = [];
                var podSeq, polSeq;
               
//                if (!utilsService.isUndefinedOrNull(mlo) && mlo !== '') {
//                    if (utilsService.isUndefinedOrNull(invoiceTo) || invoiceTo === '') {
//                        errorArr.push("Please select Invoice To for the Mlo: " + mlo);
//                        isValid = false;
//                    }
//                }

                var billingTerms = detailList[objVoyage].billingTerms;

//                if (!utilsService.isUndefinedOrNull(mlo) && mlo !== '') {
//                    if (!(billingTerms === 'SWAP' || billingTerms === 'DF')) {
//
//                        if (utilsService.isUndefinedOrNull(invoiceTo) || invoiceTo === '') {
//                            errorArr.push("Please select Invoice To for the Mlo: " + mlo);
//                            isValid = false;
//                        }
//
//                    }
//                }
                
                var flag = parseInt(detailList[objVoyage].flag || 0, 10);

                if (!utilsService.isUndefinedOrNull(mlo) && mlo !== '') {

                    if (flag >= 2) {
                        // Do nothing. Invoice To is not mandatory.
                    } else if (!(billingTerms === 'SWAP' || billingTerms === 'DF')) {

                        if (utilsService.isUndefinedOrNull(invoiceTo) || invoiceTo === '') {
                            errorArr.push("Please select Invoice To for the Mlo: " + mlo);
                            isValid = false;
                        }
                    }
                }
                
                
                if (!utilsService.isUndefinedOrNull(pod)) {
                    podSeq = pod.split('-');
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    polSeq = pol.split('-');
                }
                if (!utilsService.isUndefinedOrNull(stack)) {
                    stack = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(stack)) {
                    stack = '';
                }
                if (!utilsService.isUndefinedOrNull(shipment)) {
                    shipment = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(shipment)) {
                    shipment = '';
                }
                if (total == 0 || total == null && mlo != null) {
                    total = bookingTotalService.getBookingTotalTues(bookingHandson, Number(objVoyage));
                    bookingHandson.setDataAtRowProp(Number(objVoyage), 'totTues', total, 'loadData');
                }

                if ((mlo == 'HAP' || mlo == 'HAPAGDXB') && wo == '' && slot == 'MARSALINER' && subSlot == 'MARSALINER') {
                    errorArr.push("Please enter value in WO column, If not yet announced, enter 'TBA' for the Mlo: " + mlo);
                    isValid = false;

                }

                // specially for mlo
                if (!utilsService.isUndefinedOrNull(pol) || !utilsService.isUndefinedOrNull(pod) || !utilsService.isUndefinedOrNull(slot) || !utilsService.isUndefinedOrNull(stack)) {
                    if (total != 0 && total != null && utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO");
                        isValid = false;
                    }

                }
                // for ports
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(stack)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'AEJE1' || polv[1] == 'AEJE2' || polv[1] == 'AEJE3') && (slot == 'MARSALINER')) {
                        errorArr.push("Please select Stack for the Mlo :" + mlo);
                        isValid = false;
                    }
                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pol)) {
                    errorArr.push("Please select POL for the Mlo :" + mlo);
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pod)) {
                    errorArr.push("Please select POD for the Mlo :" + mlo);
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(slot)) {
                    errorArr.push("Please select SLOT for the Mlo :" + mlo);
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo)) {
                    if (total == 0 && modeOfBooking!='CA' && mlo != 'NLC') {
                        errorArr.push("Please fill containers value for the Mlo :" + mlo);
                        isValid = false;
                    }
                }
                if (total != 0 && total != null) {
                    if (utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO ");
                        isValid = false;
                    }
                }
                
             // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL START ---
                if (payerType === 'Prior Loading' && (utilsService.isUndefinedOrNull(payerEmail) || String(payerEmail).trim() === '')) {
                    errorArr.push("The payer does not have an email for Prior Loading, so unable to generate proforma invoice for the Mlo: " + mlo);
                    isValid = false;
                }
                // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL END ---
                
                if (weight == 0 || weight == null) {
                    if (!utilsService.isUndefinedOrNull(mlo) && modeOfBooking!='CA' && mlo != 'NLC') {
                        errorArr.push("Please Enter Value in Weight for the Mlo: " + mlo);
                        // warningMsg = "<li>Please Enter Value in
                        // Weight!</li>";
                        // isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(oog20) || !utilsService.isUndefinedOrNull(oog40)) {
                    if (oog20 != 0 || oog40 != 0) {
                        if ((utilsService.isUndefinedOrNull(oogsl) || oogsl == 0) && special != "Nil Slot Loss" && special != "DAMAGED UNIT" && special!='REEFER+OOG') {
                            errorArr.push("Please fill SlotLoss Value for the Mlo: " + mlo);
                            isValid = false;
                        }
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                    if (Number(polSeq[0]) > Number(podSeq[0])) {
                        errorArr.push("POD SEQ should be greater than POL SEQ for the Mlo: " + mlo);
                        // warningMsg = "<li>POD SEQ should be greater than POL
                        // SEQ!</li>";
                        isValid = false;
                    }
                    if ((pol == pod)) {
                        errorArr.push("POL and POD values should be different for the Mlo: " + mlo);
                        // warningMsg = "<li>POL and POD values should be
                        // different!</li>";
                        isValid = false;
                    }
                    if (podSeq[1] == undefined) {
                        errorArr.push("Please select a valid pod for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pod.</li>";
                        isValid = false;
                    }
                    if (polSeq[1] == undefined) {
                        errorArr.push("Please select a valid pol for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pol.</li>";
                        isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'AEJE1' || polv[1] == 'AEJE2' || polv[1] == 'AEJE3') && shipment == 'CY/FO' && stack == '') {
                        if (!utilsService.isUndefinedOrNull(mlo)) {
                            errorArr.push("Please select the stack for the Mlo: " + mlo);
                            // warningMsg = "<li>Please select the stack for
                            // "+mlo+".</li>";
                            isValid = false;
                        }
                    }
                }
                if(!utilsService.isUndefinedOrNull(special) && (special=='HALF HEIGHT' || special=='OVERWEIGHT UNITS') && (utilsService.isUndefinedOrNull(oogsl) || oogsl==0)){
                    errorArr.push("Please enter OOG SLOT LOSS for HALF HEIGHT container");
                    isValid = false;
                }
                if(!utilsService.isUndefinedOrNull(special) && (special=='HALF HEIGHT' ) && ((!utilsService.isUndefinedOrNull(oog20) && oog20!=0)
                        || (!utilsService.isUndefinedOrNull(oog40) && oog40!=0))){
                    errorArr.push("Please remove the OOG container for HALF HEIGHT loading");
                    isValid = false;
                }
              var totalcont=  parseInt(m20)+parseInt(m40)+parseInt(m45)+parseInt(d20)+parseInt(d40)+
                      parseInt(d45)+parseInt(r20)+parseInt(r40)+parseInt(oog20)+parseInt(oog40)+parseInt(flexi20)
                              +parseInt(flexi40)+parseInt(ri20)+parseInt(ri40)+parseInt(im51_20)+parseInt(im51_40);
              
             var oogCont=parseInt(oog20)+parseInt(oog40);
                
                if(oogCont!=totalcont && special=='OOG'){
                    errorArr.push("Please add OOG container only for special OOG");
                    isValid = false;
                }
                if (errorArr.length > 0) {
                    errorPropMsg[rowNum] = errorArr;
                }
            
        }
            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : detailList
            };
            console.log("bookingdata")
            console.log(objWholeData)
            if (isValid) {
                if (warningMsg.length > 1) {
                    logger.logError("\n" + warningMsg);
                }
                var myURL = 'booking/request/add';
                $http({
                    url : myURL,
                    data : objWholeData,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    console.log("data after save");
                    console.log(data);
                    $scope.errorData='';
                    $scope.errorDataCreditCustomer='';
debugger;
                    if (data.success) {
                        // {
                      //  logger.logSuccess("Saved Successfully!");
                        $scope.successerrormsg="Saved Successfully!";
                       var errorData="";
                       var errorDataCreditCustomer="";
                        if (data.errorList != undefined) {
                            if (data.errorList.length > 0) {
                                for ( var i = 0; i < data.errorList.length; i++) {
                                    errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                                }
                            }
                        }
                        if (data.errorListCreditCustomer != undefined) {
                            if (data.errorListCreditCustomer.length > 0) {
                                for ( var i = 0; i < data.errorListCreditCustomer.length; i++) {
                                    errorDataCreditCustomer = errorDataCreditCustomer + data.errorListCreditCustomer[i] ;
                                }
                            }
                        }
                        if (errorData != undefined && errorData!='' && errorData!=null) {
                            $scope.errorData=errorData;
                            
                           
                      //  logger.logError(errorData);
                        }
                        
                        if (errorDataCreditCustomer != undefined && errorDataCreditCustomer!='' && errorDataCreditCustomer!=null) {
                            $scope.errorDataCreditCustomer=errorDataCreditCustomer;
                        }
                        $scope.addBookReqResult = angular.copy(data);
                        if (data.portsSplitList != null) {
                            $scope.slotheader = data.portsSplitList.slotSet;
                            $scope.slotReportList = data.portsSplitList.resultList;
                            $scope.purchaseQuoteExistls=data.purchaseQuoteExist != null ? data.purchaseQuoteExist : [];
                        }
                        for (i = 0; i < data.bookingRequest.length; i++) {
                            var quotationCode = "", codes = "";
                            angular.forEach(data.bookingRequest, function(value, key) {
                                if (value.quotation == false) {
                                    if (quotationCode == '') {
                                        quotationCode = value.mlo;
                                    } else {
                                        quotationCode = quotationCode + ', ' + value.mlo;
                                    }
                                }
                            });
                        }
                        if($scope.purchaseQuoteExistls.length > 0){
                                $scope.quoteNtExist = quotationCode;
                                $scope.purchaseQuote = $scope.purchaseQuoteExistls;
                                ngDialog.open({
                                    template : 'myModalContentl',
                                    scope : $scope,
                                    showClose: false
                                });
                        }else{
                            if(quotationCode!=undefined && quotationCode!=''){
                            $scope.view = "No Quotation available for these Customers : " + quotationCode ;
                            if ($scope.errorDataCreditCustomer !=undefined && $scope.errorDataCreditCustomer !='') {
                                $scope.errorData =  $scope.errorDataCreditCustomer ;
                            }
                            ngDialog.openConfirm({
                                template : 'quotation',
                                preCloseCallback : 'preCloseCallbackOnScope',
                                scope : $scope
                            }).then(function(value) {

                            });
                            
                        }else{
                            if ($scope.errorDataCreditCustomer !=undefined && $scope.errorDataCreditCustomer !='') {
                                $scope.errorData =  $scope.errorDataCreditCustomer ;
                            }
                            ngDialog.openConfirm({
                                template : 'quotation',
                                preCloseCallback : 'preCloseCallbackOnScope',
                                scope : $scope
                            }).then(function(value) {

                            });
                        }
                         }
                        $('#add,#update').attr('disabled', false);
                        if(errorData!=undefined && errorData!=''){
                            
                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +errorData+ '  <div class="modal-footer">' +

                                '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                                plain : true,
                                scope : $scope
                            })
                            
                            }
                    } else {
                        console.log("inside error data")
                        var errorData = '';
                        if (data.errorList != undefined) {
                            if (data.errorList.length > 0) {
                                for ( var i = 0; i < data.errorList.length; i++) {
                                    errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                                }
                            }
                        }
                        $scope.errorData=  errorData;
                        //logger.logError(errorData);
                        if(errorData!=undefined && errorData!=''){
                      
                        ngDialog.openConfirm({
                            template :

                            ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +errorData+ '  <div class="modal-footer">' +

                            '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                            plain : true,
                            scope : $scope
                        })
                        
                        }
                        

                        $('#add,#update').attr('disabled', false);

                    }
                }).error(function(data) {
                    $('#add,#update').attr('disabled', false);
                });
           } else {
               $scope.errorData=errorPropMsg;//  logger.getErrorHtmlList(errorPropMsg);
                //logger.logError(logger.getErrorHtmlList(errorPropMsg));
               if(errorPropMsg!=undefined && errorPropMsg!=''){
                ngDialog.openConfirm({
                    template :

                    ' <div class="modal-header">ERROR</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +logger.getErrorHtmlList(errorPropMsg)+ '  <div class="modal-footer">' +

                    '    <button class="btn btn-danger" ng-click="closeThisDialog()">Close</button>' + '  </div>',                  
                    plain : true,
                    scope : $scope
                })
               }
                $timeout(function() {
                    $('.toast').attr('style', 'width: 450px !important')
                }, 1);
                isValid = true;
                $('#add,#update').attr('disabled', false);
            }
        };

        $scope.saveDraftBooking = function(bookingRequestForm, bookingRequest) {
            var detailList = bookingHandson.getData();
            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : bookingHandson.getData()
            };
            var myURL = 'booking/request/addDraftBooking';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Draft Saved Successfully!");
                    $state.go('app.salesmarketing.bookingrequest.list');
                } else {
                    var errorData = '';
                    if (data.errorList != undefined) {
                        if (data.errorList.length > 0) {
                            for ( var i = 0; i < data.errorList.length; i++) {
                                errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                            }
                        }
                    }
                    logger.logError(errorData);
                }
                $('#saveAsDraft').attr('disabled', false);
            }).error(function(data) {
                var errorData = '';
                if (data.errorList != undefined) {
                    if (data.errorList.length > 0) {
                        for ( var i = 0; i < data.errorList.length; i++) {
                            errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                        }
                    }
                }
                logger.logError(errorData);
                $('#saveAsDraft').attr('disabled', false);
            });

        };

    }

    $scope.preCloseCallbackOnScope = function(value) {
        bookingService.setObject($scope.addBookReqResult);
        $state.go('app.salesmarketing.bookingrequest.editAdd');
        return true;
    };
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        bookingService.setObject($scope.addBookReqResult);
        $state.go('app.salesmarketing.bookingrequest.editAdd');
        return true;
    }
    $scope.graph = function(bookingHandson, graphTeus) {
        if (bookingHandson != undefined && $scope.hansonpol != undefined) {
            var handsonData = bookingHandson.getData();
            var totalSum = [];
            for ( var i = 0; i < $scope.hansonpol.length; i++) {
                /* Sum for pol Starts */
                var polSum = 0;
                var polgroupSum = 0;
                var podSum = 0;
                var podgroupSum = 0;
                var selectedPolList = $filter('filter')(handsonData, {
                    pol : $scope.hansonpol[i]
                }, true);
                polSum = $scope.portTotalSum(selectedPolList);

                if (i != 0) {
                    var subTotalList = [];
                    for ( var k = 0; k < i; k++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pol : $scope.hansonpol[k]
                        }, true);
                        for ( var l = 0; l < selectedList.length; l++) {
                            polgroupSum += selectedList[l].totTues;
                        }
                    }
                }
                /* sum for pol ends */

                /* sum for pod starts */
                var selectedPodList = $filter('filter')(handsonData, {
                    pod : $scope.hansonpol[i]
                }, true);
                podSum = $scope.portTotalSum(selectedPodList);
                if (i != 0) {
                    var subTotalList = [];
                    for ( var n = 0; n < i; n++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pod : $scope.hansonpol[n]
                        }, true);
                        for ( var o = 0; o < selectedList.length; o++) {
                            podgroupSum += selectedList[o].totTues;
                        }
                    }
                }
                var polTotal = polSum + polgroupSum;
                var podTotal = podSum + podgroupSum;
                var total = 0;
                if (polTotal > 0) {
                    total = polTotal - podTotal;
                }
                /* sum for pod ends */
                totalSum.push(total);
            }
            if ($scope.vesselcapacity > 0) {
                var unUtilizedCapacity = $scope.vesselcapacity - 567;
                $('#container').highcharts({
                    chart : {
                        type : 'bar',
                        width : 500,
                    },
                    title : {
                        text : 'Vessel Allocation'
                    },
                    xAxis : {
                        categories : $scope.polListhands,
                        title : {
                            text : null
                        }
                    },
                    yAxis : {
                        min : 0,
                        title : {
                            text : 'Total vessel capacity consumption'
                        },
                        labels : {
                            overflow : 'justify'
                        },
                        max : unUtilizedCapacity
                    },
                    tooltip : {
                        shared : true
                    },
                    plotOptions : {
                        column : {
                            stacking : 'normal',
                            dataLabels : {
                                enabled : true,
                                color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                                style : {
                                    textShadow : '0 0 3px black'
                                }
                            }
                        },
                        series : {
                            color : 'green',
                            title : {
                                text : null
                            }
                        }
                    },
                    series : [ {
                        data : totalSum
                    } ]
                });
            }
        }

    }

    $scope.portTotalSum = function(portList) {
        var polSum = 0;
        for ( var i = 0; i < portList.length; i++) {
            polSum += portList[i].totTues;
        }
        return polSum;
    }

    $scope.helpVideo = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'bookingRequestHelpModal',
            scope : $scope,
            controller : $controller('bookingRequestHelpCtrl', {
                $scope : $scope
            })
        });
    };

    $scope.bookreqAlgorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'bookingRequestAlgorithmModal',
            scope : $scope,
            controller : $controller('bookingRequestAlgorithmCtrl', {
                $scope : $scope
            })
        });
    }

});

app.controller('bookingRequestHelpCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('bookingRequestAlgorithmCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('bookingEditAddCtrl', function($scope, $filter, $rootScope, $state, $http, $location, logger, $log, ngDialog, $modal, $timeout, utilsService, bookingService, sharedProperties, validationService, bookingTotalService, toaster) {
    var bookingHandson;
    var myObject = {};
    myObject = bookingService.getObject();
    var customerarray = [];
    $scope.isAgent = myObject.agent;
    var bookingRequestNo = null;
    if (typeof myObject.bookingRequestHeader != "undefined")
        bookingRequestNo = myObject.bookingRequestHeader.bookingRequestNo;

    if (bookingRequestNo != null) {
        $location.search('bookingRequestNo', bookingRequestNo);
    } else {
        bookingRequestNo = $location.search().bookingRequestNo;
    }
    var copycustomerarray = {
        customer : '',
        tues : '',
        weight : ''
    };

    var slotarray = [];

    var copyslotarray = {
        slot : '',
        tues : '',
        weight : ''
    };
    
    $scope.getportiso = function(data) {
        $scope.portisoList = [];
        $http.post('booking/request/getportiso', data).success(function(data) {
            $scope.portisoList = data.portisoList;
        }).error(function(data) {
            logger.logError("Error loading Port ISO");
        });
    };

    // ADDED: Fetch Port ISO Master for Handsontable ISO Columns
    $http.get('booking/request/getportisomaster').success(function(data) {
        $scope.portIsoList = [];
        $scope.portIsoMap = {};
        $scope.portisoListMaster = data.portisoList;
        angular.forEach(data.portisoList, function(value) {
            $scope.portIsoList.push(value.id || value.port_code || value.text);
        });
        angular.forEach(data.portList, function(value) {
            $scope.portIsoMap[value.id] = value.text;
        });
        bookingTotalService.setPortIsoSourceList($scope.portIsoList);
        bookingTotalService.setPortIsoMap($scope.portIsoMap);
    }).error(function() {
        logger.logError("Error loading Port ISO Master List");
    });

    // Added for chart
    $scope.data4 = [];

    // Added for SSF
    var ssfteus = 0;

    $scope.priorityList = [];
    $scope.allocationList = [];
    $scope.vesselList = [];
    $scope.serviceList = [];
    $scope.hansonslotList = [];
    $scope.hansonsubslotList = [];
    // handson
    $scope.hansonpayer = [];
    $scope.handsonpolvalue = [];
    $scope.podListhands = [];
    $scope.polListhands = [];
    $scope.vesselcapacity = 0;
    $scope.slotallocteus = 0;
    $scope.slotallocweight = 0;
    $scope.slotallocpercentage = 0;
    $scope.slotutilteus = 0;
    $scope.slotutilweight = 0;
    $scope.slotutilpercentage = 0;
    slotweightpercentage: 0,
    // Added for SSF
    $scope.ssfallocteus = 0;
    $scope.ssfallocweight = 0;
    $scope.ssfallocpercentage = 0;
    $scope.ssfutilteus = 0;
    $scope.ssfutilweight = 0;
    $scope.ssfutilpercentage = 0;

    $scope.totalallocation = 0;
    $scope.totalutilized = 0;
    $scope.mloList = [];
    $scope.validated = false;
    $scope.handson;
    $scope.robList = [];
    $scope.podList = [];
    $scope.polList = [];
    $scope.isRobView = false;
    $scope.isRobView = false;
    $scope.bookingRequest = {
        bookReqDt : '',
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        moves : 0,
        vesselCapacity : '',
        slotallocteus : 0,
        slotallocweight : 0,
        slotallocpercentage : 0,
        slotutilteus : 0,
        slotutilweight : 0,
        slotutilpercentage : 0,
        totalallocation : 0,
        totalutilized : 0,
        tm20 : 0,
        tm40 : 0,
        tm45 : 0,
        td20 : 0,
        td40 : 0,
        td45 : 0,
        tr20 : 0,
        tr40 : 0,
        toog20 : 0,
        toog40 : 0,
        toogsl : 0,
        tri20 : 0,
        tri40 : 0,
        tmh40 : 0,
        tdh40 : 0,
        trh40 : 0,
        tdi20 : 0,
        tdi40 : 0,

        tdi45 : 0,

        tmi20 : 0,
        tmi40 : 0,

        todo20 : 0,
        todo40 : 0,

        toogi20 : 0,
        toogi40 : 0,

        tflexi20 : 0,
        tflexi40 : 0,
        tim51_20 : 0,
        tim51_40 : 0,
        isEdit : false
    };
    $scope.bookingRequest.isEdit = true;
    $scope.pod = [];
    $scope.polBasedLoad = true;
    $scope.bookingRequest.bookingRequestNo = bookingRequestNo;
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        onDropdownHide : function(event) {
            $timeout(function() {
                if($scope.pol==undefined || $scope.pol==null || $scope.pol.length==0){
                    $scope.polBasedLoad = true;;
                }else {
                    $scope.polBasedLoad = false;                    
                }
            }, 2);

        }
    });
    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
    });
    $(".multiselect").addClass("width_100 input-sm line-height-5");

    $scope.loadSubmitData = function() {
        $('.LoadingIndicator').show();
        if (bookingHandson != undefined) {
            bookingHandson.loadData([]);
        }
        polList();
    }; // for validation

    $rootScope.isEdit = false;
    $scope.validate = function(bookingRequestForm, bookingRequest) {
        $('#add,#update').attr('disabled', true);
        $scope.pol = '';
        $scope.pod = '';
        var errorObj = {};
        var errorMsg = "Same Values repeated for the columns Customer, POL, POD, FPOD, Stack, Slot, SubSlot, Invoice To, Shipment, Special,Billing Terms..";
        bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
        /*$timeout(function() {
            var errorKey = bookingTotalService.getHandsonTotalValidation(bookingHandson, $filter);
            errorObj[errorKey.join()] = errorMsg;
            if (errorKey.length == 0) {
                // if (new
                // validationService().checkFormValidity($scope.bookingRequestForm))
                // {
                if (!$rootScope.isEdit) {
                    $scope.chu(bookingRequestForm, bookingRequest);
                } else {
                    $scope.update(bookingRequestForm, bookingRequest);

                }
                // } else {
                // toaster.pop('error', "Please fill the required fields",
                // logger.getErrorHtmlNew($scope.bookingRequestForm.$validationSummary),
                // 555000, 'trustedHtml');
                // }
            } else {
                logger.logError('Please correct the errors' + logger.getErrorHtml(errorObj));
                $('#add,#update').attr('disabled', false);
            }
        }, 1000);*/
        if (!$rootScope.isEdit) {
            $scope.chu(bookingRequestForm, bookingRequest);
        } else {
            $scope.update(bookingRequestForm, bookingRequest);

        }
        // $('#add,#update').attr('disabled',false);
    };

    
    
 // Ensure this exists in your Edit controller
    $scope.$watch('bookingRequest.portiso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var dataObject = {
                bookingDate : $scope.bookingRequest.bookReqDt,
                vesselId : $scope.bookingRequest.vesselId,
                sectorId : $scope.bookingRequest.sectorId,
                voyage : $scope.bookingRequest.voyageNo,
                portiso : newValue
            };

            $scope.polList = [];
            $http.post('booking/request/getportbasedISO', dataObject).success(function(data) {
                $scope.hansonpol = [];
                angular.forEach(data.portList, function(value) {
                    $scope.hansonpol.push(value.portCode);
                });
                $scope.polListhands = angular.copy($scope.hansonpol);
                $scope.polList = angular.copy($scope.hansonpol);
                
                $timeout(function() {
                    $('#pol').multiselect('rebuild');
                    $('#pol').multiselect('updateButtonText');
                }, 500);
            });
        }
    });
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();

    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }

    var today = dd + '/' + mm + '/' + yyyy;

    $scope.bookingRequest.bookReqDt = today;

    $scope.getDropdownvalue = function() {
        $http.get('booking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
            $scope.subSlotList = datas.subSlotList;
            $scope.hansonslot = [];
            $scope.hansonSubslot = [];
            angular.forEach($scope.slotList, function(value, key) {
                $scope.hansonslot.push(value.slotShortName);
            });
            angular.forEach($scope.subSlotList, function(value, key) {
                $scope.hansonSubslot.push(value.slotShortName);
            });
            $scope.hansonslotList = $scope.hansonslot;
            $scope.hansonsubslotList = $scope.hansonSubslot;
        }).error(function(data) {
        });

        $http.get('booking/request/mlo').success(function(datas) {
            $scope.mloList = datas;

            $http.get('booking/request/stack').success(function(datas) {

                $scope.stackList = datas;
                $scope.hansonstack = [];
                angular.forEach(datas, function(value, key) {
                    $scope.hansonstack.push(value.stackCode);
                });
                $scope.hansonstackList = $scope.hansonstack;
                handson();
                $scope.bookingRequest.voyageNo = $scope.voyageNo;
            })

        }).error(function(data) {
        });
        $http.get('booking/request/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
        });
    };

    $scope.bookResult = bookingTotalService.getBookingVessel(bookingRequestNo);
    $scope.bookResult.then(function(data) {
        $scope.bookingRequest.vesselId = data.bookingRequestHeader.vesselId;
        $scope.voyageNo = data.bookingRequestHeader.voyageNo;
        $scope.priorityList = data.listBookingRequestBean;
        console.log($scope.priorityList);
        $scope.allocationList = data.allocationList;
        // $scope.bookingRequest.bookReqDt =
        // data.bookingRequestHeader.bookReqDt;
    });

    function polList() {
        if ($scope.pol != undefined && $scope.pol.length > 0) {
            var podList = $scope.pod.length;
            $scope.pod = podList == 0 ? [] : $scope.pod;
            $scope.getEditvalues1(bookingRequestNo, $scope.pol, $scope.pod,$scope.slot);
            if (bookingHandson != undefined)
                bookingTotalService.initBookingTotalData(bookingHandson);
        }
    }
    ;

    $scope.getEditvalues1 = function(bookingRequestNo, pol, pod,slot) {
        $scope.bookingRequest.isEdit = true;
        $http.get('booking/request/editbookingRequestPol?bookingRequestId=' + bookingRequestNo + "&pol=" + pol + "&pod=" + pod+"&slot="+slot).success(function(datas) {
            if (datas.bookingRequestHeader.vesselId != null) {
                $('.LoadingIndicator').hide();
                $scope.getEditAddValues(datas);
                
                var dataObject = {
                        bookingDate: datas.bookingRequestHeader.bookReqDt,
                        vesselId: datas.bookingRequestHeader.vesselId,
                        sectorId: datas.bookingRequestHeader.sectorId,
                        voyage: datas.bookingRequestHeader.voyageNo
                    };
                    
                    // This is the missing call that triggers the ISO list load
                    $scope.getportiso(dataObject);
                
            } else {
                $('.LoadingIndicator').hide();
                $scope.loadHandsonTable();
            }
        }).error(function(datas) {
        });

    }
    
 // Add this to your controllers
    $scope.getportisoForEdit = function(dataObject) {
        $http.post('booking/request/getportiso', dataObject).success(function(data) {
            $scope.portisoList = data.portisoList;
            // Rebuild/Update your selectivity/dropdown here
        }).error(function(data) {
            logger.logError("Error loading Port ISO");
        });
    };

    $http.get('transbooking/request/fpod').success(function(datas) {

        $scope.fpodList = datas.fpodList;
        $scope.hansonfpod = [];
        angular.forEach(datas.fpodList, function(value, key) {
            $scope.hansonfpod.push(value.id);

        });
        $scope.hansonfpodList = $scope.hansonfpod;

    }).error(function(data) {
    });

    $scope.getDropdownvalue();

    $scope.$watch('bookingRequest.vesselId', function(newValue, oldValue) {
        $scope.bookingRequest.voyageNo = ''
        $scope.bookingRequest.sectorId = ''
        $scope.voyageList = [];
        $scope.sectorList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.bookingRequest.vesselId);

        }
    });

    // Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            $scope.robList = [];
            $scope.isRobView = false;
        });
    };

    $scope.getVoyageOnEdit = function(vesselId, voyage) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            $scope.bookingRequest.voyageNo = voyage;
        });
    };

    $scope.$watch('bookingRequest.voyageNo', function(newValue, oldValue) {
        $scope.bookingRequest.sectorId = ''
        $scope.sectorList = [];
        if (newValue != '') {
            $scope.onChangeVoyage($scope.bookingRequest.voyageNo);
            $scope.FetchPortOnEdit($scope.bookingRequest.voyageNo);
            $scope.getRobList($scope.bookingRequest.voyageNo);
        }
    });

    $scope.getRobList = function(voyageNo) {
        var obj = {
            voyageNo : voyageNo
        };
        $http.post('booking/request/robList', obj).success(function(data) {
            // console.log(data)
            if (data.bookingRequest.length == 0) {
                $scope.isRobView = false;
            }
            $scope.robList = data.bookingRequest;
        }).error(function(data) {
        });
    }
    $scope.viewRob = function() {
        if ($scope.robList.length > 0) {
            $scope.isRobView = true;
        } else {
            $scope.isRobView = false;
        }
    }

    // getService
    $scope.onChangeVoyage = function(voyageNo) {
        $http.post('booking/request/service', voyageNo).success(function(data) {
            $scope.bookingRequest.sectorId = data.serviceList[0].id;
            $scope.getCapacity($scope.bookingRequest.vesselId, $scope.bookingRequest.sectorId);
            
            // ADDED: Load Port ISO on Voyage Change
            var dataObject = {
                bookingDate: $scope.bookingRequest.bookReqDt,
                vesselId: $scope.bookingRequest.vesselId,
                sectorId: $scope.bookingRequest.sectorId,
                voyage: $scope.bookingRequest.voyageNo
            };
            $scope.getportiso(dataObject);
        }).error(function(data) {
        });
    };

    $scope.getCapacity = function(vesselId, sectorId) {

        $http.get('booking/request/vesselcapacity?vessel=' + vesselId + '&sector=' + sectorId).success(function(datas) {
            $scope.vesselcapacity = datas;
            if ($scope.vesselcapacity > 0) {
                // $scope.graph($scope.vesselcapacity, $scope.totalutilized);
            }

        }).error(function(datas) {
        });
    };
    // to be commented
    // Get Priority Loading
    $scope.onChangePriorityAndSlot = function(vesselId, sectorId) {

        var bookingDate = $scope.bookingRequest.bookReqDt;

        var dataObject = {
            bookingDate : bookingDate,
            vesselId : vesselId,
            sectorId : sectorId,
            voyage : $scope.bookingRequest.voyageNo
        };

        $http.post('booking/request/priorityloadingandallocation', dataObject).success(function(data) {
            $scope.priorityList = data.listBookingRequestBean;
            $scope.allocationList = data.allocationList;

        }).error(function(data) {
        });

    }

    // Get Priority Loading Edit
    $scope.onChangePriorityAndSlotEdit = function(vesselId, sectorId, bookReqDt, slotarray) {

        var bookingDate = bookReqDt;

        var dataObject = {
            bookingDate : bookReqDt,
            vesselId : vesselId,
            sectorId : sectorId,
            voyage : $scope.bookingRequest.voyageNo
        };

        $http.post('booking/request/priorityloadingandallocation', dataObject).success(function(data) {
            if (data != null) {
                $scope.priorityList = data.listBookingRequestBean;
                $scope.allocationList = data.allocationList;
            }

        }).error(function(data) {
        });

    }

    $scope.fetchAllocationEdit = function(slotarray, allocationList) {
        for ( var i = 0; i < slotarray.length; i++) {
            angular.forEach($scope.allocationList, function(value, key) {
                if (value.slotCode == slotarray[i].slot) {
                    value.slotutilteus = slotarray[i].tues;
                    value.slotutilweight = slotarray[i].weight;

                    $scope.allocationList[key].slotutilteus = slotarray[i].totTues;
                    $scope.allocationList[key].slotutilweight = slotarray[i].weight;

                    var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotutilpercentage = 0;
                    }

                    // weight percentage
                    var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                    var newnumber = totalweightPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotweightpercentage = 0;
                    }

                    var graphTeus = slotarray[i].tues;
                    $scope.graphEdit($scope.vesselcapacity, $scope.totalutilized);

                }

            });

        }
    }

    $scope.fetchPriorityEdit = function(customerarray, priorityList) {
        for ( var i = 0; i < customerarray.length; i++) {
            angular.forEach(priorityList, function(value, key) {
                if (value.customer == customerarray[i].customer) {
                    value.priorityutilteus = customerarray[i].tues;
                    value.priorityutilweight = customerarray[i].weight;

                    var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        value.priorityutilpercentage = newnumber + '%';
                    } else {
                        value.priorityutilpercentage = 0;
                    }

                }

            });
        }
    }

    $scope.graphEdit = function(vesselcapacity, graphTeus) {
        if (vesselcapacity > 0) {
            var unUtilizedCapacity = vesselcapacity - graphTeus;
            $('#container').highcharts({
                chart : {
                    type : 'column',
                    width : 500,
                },
                title : {
                    text : 'Vessel Allocation'
                },
                xAxis : {
                    categories : $scope.hansonpol
                },
                yAxis : {
                    min : 0,
                    title : {
                        text : 'Total vessel capacity consumption'
                    }
                },
                tooltip : {
                    shared : true
                },
                plotOptions : {
                    column : {
                        stacking : 'normal',
                        dataLabels : {
                            enabled : true,
                            color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                            style : {
                                textShadow : '0 0 3px black'
                            }

                        }
                    },
                    series : {
                        color : 'green',
                        pointWidth : 50
                    }
                },
                series : [ {
                    color : 'red',
                    name : 'Un Utilized Capacity',
                    data : [ unUtilizedCapacity ]
                }, {
                    color : 'Green',
                    name : 'Utilized Capacity',
                    data : [ graphTeus ]
                } ]
            });
        }

    }

    /*
     * $scope.$watch('pol', function(newValue, oldValue) { if (newValue != '' &&
     * bookingHandson !=undefined) {
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter);
     * bookingTotalService.filterPolPodBased
     * (bookingHandson,newValue,null,$filter); var total =
     * bookingTotalService.loadSelectedPol(bookingHandson,newValue);
     * console.log(total); } else{ $scope.pol = ''; if(bookingHandson
     * !=undefined){
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter); } } });
     */

    /*
     * $scope.$watch('pod', function(newValue, oldValue) { if (newValue != '' &&
     * bookingHandson != undefined) { var polSelec = angular.copy($scope.pol); //
     * polSelec = polSelec.split("-"); var podSelec = angular.copy(newValue);
     * podSelec = podSelec.split("-"); // if(Number(podSelec[0]) >
     * Number(polSelec[0])){
     * bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
     * bookingTotalService.filterPolPodBased(bookingHandson, '', newValue,
     * $filter); var total = bookingTotalService.loadSelectedPod(bookingHandson,
     * newValue); console.log(total); // }else{ // $scope.pod = ''; //
     * if(bookingHandson !=undefined){ //
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter); // } // } }
     * else { $scope.pod = ''; if (bookingHandson != undefined && $scope.pol !=
     * '') { bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
     * bookingTotalService.filterPolPodBased(bookingHandson, $scope.pol, null,
     * $filter); } else if (bookingHandson != undefined) {
     * bookingTotalService.loadUnFilteredList(bookingHandson, $filter); } } });
     */

//    $scope.$watch('slot', function(newValue, oldValue) {
//        if (newValue != '' && bookingHandson != undefined) {
//            bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//            bookingTotalService.filterSlotBased(bookingHandson, $scope.pod, newValue, $filter);
//        } else {
//            // $scope.pod = '';
//            if (bookingHandson != undefined && $scope.pol != '') {
//                bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//                bookingTotalService.filterSlotBased(bookingHandson, $scope.pod, newValue, $filter);
//            } else if (bookingHandson != undefined) {
//                bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//            }
//        }
//    });

    // cancel Functionality
    $scope.cancel = function() {
        $location.path("/booking/bookingrequest");
    };
    $scope.speedExp = /^[0-9]{1,10}$/;
    $scope.decimalRegExp = /^[1-9]\d*(\.\d+)?$/;
    var handsonStackList = angular.copy($scope.hansonstackList);
    var stackValidator = function(value, callback) {
        setTimeout(function() {
            var stack = [];
            if (value.indexOf(',') > -1) {
                stack = value.split(',')
            } else {
                stack.push(value);
            }
            var result = bookingTotalService.checkValidStack(stack, $scope.hansonstackList)
            callback(result);
        }, 10);
    };
    function handson() {
        $scope.FetchPortOnEdit = function(voyageNo) {
            debugger
            $http.post('booking/request/pod', voyageNo).success(function(datas) {
                $scope.podList = datas;
                $scope.hansonpod = [];
                angular.forEach(datas, function(value, key) {
                    $scope.hansonpod.push(value.portCode);

                });
                $scope.podListhands = angular.copy($scope.hansonpod);
                $scope.podList = angular.copy($scope.hansonpod);

                $timeout(function() {
                    $('#pod').multiselect('deselectAll', false);
                    $('#pod').multiselect('updateButtonText');
                    $("#pod").multiselect('rebuild');
                }, 2, false);
            });

            $http.post('booking/request/port', voyageNo).success(function(datas) {

            	$scope.polList = datas;
                $scope.hansonpol = [];
                angular.forEach(datas, function(value, key) {
                    $scope.hansonpol.push(value.portCode);
                });
                $scope.polListhands = angular.copy($scope.hansonpol);
                $scope.polList = angular.copy($scope.hansonpol);
                $scope.graph(bookingHandson, $scope.polListhands);

                // 1. Assign Scope
                if ($scope.polList.length === 1) {
                    $scope.pol = [$scope.polList[0]];
                    $scope.polBasedLoad = false;
                } else {
                    $scope.pol = [];
                }

                // 2. Command the UI
                $timeout(function() {
                    if ($scope.polList.length === 1) {
                        $('#pol').multiselect('select', $scope.polList[0]);
                    } else {
                        $('#pol').multiselect('deselectAll', false);
                    }
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                }, 2, false);

                if (bookingHandson != undefined) {
                    var columnsval = bookingTotalService.getColumnProperties($scope.quotationList, $scope.mloList, $scope.hansonstackList, $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent);
                    bookingHandson.updateSettings({
                        columns : columnsval
                    });
                }
            }).error(function(data) {

            });
        };

        var handsonStackList = angular.copy($scope.hansonstackList);

        $scope.loadHandsonTable = function() {
            var myData = [];
            for ( var i = 0; i < 15; i++) {
                var json = bookingTotalService.getBookingJson();
                myData.push(json);
            }
            $scope.loadJSon = angular.copy(myData);

            var bookingsplitteus = [];
            var container = document.getElementById('bookingRequestHandson'), save = $('save');
            bookingHandson = new Handsontable(container, {
                data : myData,
                height: 500,           
                width: '100%',
                fixedColumnsLeft : 3,
                manualColumnFreeze : true,
                rowHeights : 30,
                stretchH : 'all',
                preventOverflow: 'horizontal',
                viewportColumnRenderingOffset: 20,
                viewportRowRenderingOffset: 20,
                contextMenu : true,
                autoWrapRow : true,
                nativeScrollbars : true,
                formulas : true,
                rowHeaders : true,
                beforeRemoveRow : function(index, amount) {
                    var isTrue = false;
                    console.log(bookingHandson.getData());
                    return $scope.contextDelete(index, amount);

                },
                // autoWrapRow : true,
                // colWidths : bookingTotalService.getColWidths(),
                colHeaders : bookingTotalService.getColHeaders(),
                columns : bookingTotalService.getColumnProperties($scope.quotationList,$scope.mloList, $scope.hansonstackList, $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent),
                tabMoves : {
                    row : 0,
                    col : 1
                },

                cells : function(row, col, prop) {
                    var cellProperties = {};
                    if (prop == 'TOTAL_TUES') {
                        cellProperties.readOnly = true;
                    } else {
                        cellProperties.readOnly = false;
                    }
                    return cellProperties;
                },

                afterChange : function(change, source) {
                    bookingTotalService.onChangeMloPayer(change, source, bookingHandson, logger);
                    bookingTotalService.syncPortIso(change, source, bookingHandson);
                    if (source === 'paste') {
                        bookingsplitteus = [];
                        var rownum = change[0][0];

                        if (change[0][1] == 'm20') {
                            $scope.bookingRequest.tm20 = getpasteTm20('m20');
                        }
                        if (change[0][1] == 'm40') {
                            $scope.bookingRequest.tm40 = getpasteTm20('m40');
                        }

                        if (change[0][1] == 'm45') {
                            $scope.bookingRequest.tm45 = getpasteTm20('m45');
                        }

                        if (change[0][1] == 'd20') {
                            $scope.bookingRequest.td20 = getpasteTm20('d20');
                        }

                        if (change[0][1] == 'd40') {
                            $scope.bookingRequest.td40 = getpasteTm20('d40');
                        }

                        if (change[0][1] == 'd45') {
                            $scope.bookingRequest.td45 = getpasteTm20('d45');
                        }

                        if (change[0][1] == 'r20') {
                            $scope.bookingRequest.tr20 = getpasteTm20('r20');
                        }

                        if (change[0][1] == 'r40') {
                            $scope.bookingRequest.tr40 = getpasteTm20('r40');
                        }
                        if (change[0][1] == 'oog20') {
                            $scope.bookingRequest.toog20 = getpasteTm20('oog20');
                        }
                        if (change[0][1] == 'oog40') {
                            $scope.bookingRequest.toog40 = getpasteTm20('oog40');
                        }
                        if (change[0][1] == 'ri20') {
                            $scope.bookingRequest.tri20 = getpasteTm20('ri20');
                        }
                        if (change[0][1] == 'ri40') {
                            $scope.bookingRequest.tri40 = getpasteTm20('ri40');
                        }
                        if (change[0][1] == 'mh40') {
                            $scope.bookingRequest.tmh40 = getpasteTm20('mh40');
                        }
                        if (change[0][1] == 'dh40') {
                            $scope.bookingRequest.tdh40 = getpasteTm20('dh40');
                        }
                        if (change[0][1] == 'rh40') {
                            $scope.bookingRequest.trh40 = getpasteTm20('rh40');
                        }
                        if (change[0][1] == 'di20') {
                            $scope.bookingRequest.tdi20 = getpasteTm20('di20');
                        }
                        if (change[0][1] == 'di40') {
                            $scope.bookingRequest.tdi40 = getpasteTm20('di40');
                        }

                        if (change[0][1] == 'di45') {
                            $scope.bookingRequest.tdi45 = getpasteTm20('di45');
                        }

                        if (change[0][1] == 'mi20') {
                            $scope.bookingRequest.tmi20 = getpasteTm20('mi20');
                        }
                        if (change[0][1] == 'mi40') {
                            $scope.bookingRequest.tmi40 = getpasteTm20('mi40');
                        }

                        if (change[0][1] == 'odo20') {
                            $scope.bookingRequest.todo20 = getpasteTm20('odo20');
                        }
                        if (change[0][1] == 'odo40') {
                            $scope.bookingRequest.todo40 = getpasteTm20('odo40');
                        }

                        if (change[0][1] == 'oogi20') {
                            $scope.bookingRequest.toogi20 = getpasteTm20('oogi20');
                        }
                        if (change[0][1] == 'oogi40') {
                            $scope.bookingRequest.toogi40 = getpasteTm20('oogi40');
                        }

                        if (change[0][1] == 'flexi20') {
                            $scope.bookingRequest.tflexi20 = getpasteTm20('flexi20');
                        }
                        if (change[0][1] == 'flexi40') {
                            $scope.bookingRequest.tflexi40 = getpasteTm20('flexi40');
                        }
                        if (change[0][1] == 'im51_20') {
                            $scope.bookingRequest.tim51_20 = getpasteTm20('im51_20');
                        }
                        if (change[0][1] == 'im51_40') {
                            $scope.bookingRequest.tim51_40 = getpasteTm20('im51_40');
                        }

                        var rlen = bookingHandson.countRows();
                        var m20 = isNaN(this.getDataAtCell(rlen - 1, 7)) ? 0 : this.getDataAtCell(rlen - 1, 7);
                        if (m20 == null) {
                            this.setDataAtCell(rlen - 1, 7, 0, 'edit');
                        } else {
                            this.setDataAtCell(rlen - 1, 7, m20, 'edit');
                        }

                        var pasteTotal = 0, pasteCont = 0, pastetotal20 = 0, pastetotal40 = 0, pastetotempty = 0, pastetotladen = 0, pastetoogsl = 0;
                        for ( var row = 0; row <= rlen; row++) {
                            var m20 = isNaN(this.getDataAtRowProp(row, 'm20')) ? 0 : this.getDataAtRowProp(row, 'm20');
                            console.log("m20" + m20);

                            var m40 = isNaN(this.getDataAtRowProp(row, 'm40')) ? 0 : this.getDataAtRowProp(row, 'm40');
                            var tm40 = 2 * (isNaN(this.getDataAtRowProp(row, 'm40')) ? 0 : this.getDataAtRowProp(row, 'm40'));
                            var m45 = isNaN(this.getDataAtRowProp(row, 'm45')) ? 0 : this.getDataAtRowProp(row, 'm45');
                            var tm45 = 2 * (isNaN(this.getDataAtRowProp(row, 'm45')) ? 0 : this.getDataAtRowProp(row, 'm45'));
                            var d20 = isNaN(this.getDataAtRowProp(row, 'd20')) ? 0 : this.getDataAtRowProp(row, 'd20');
                            var d40 = isNaN(this.getDataAtRowProp(row, 'd40')) ? 0 : this.getDataAtRowProp(row, 'd40');
                            var td40 = 2 * (isNaN(this.getDataAtRowProp(row, 'd40')) ? 0 : this.getDataAtRowProp(row, 'd40'));
                            var d45 = isNaN(this.getDataAtRowProp(row, 'd45')) ? 0 : this.getDataAtRowProp(row, 'd45');
                            var td45 = 2 * (isNaN(this.getDataAtRowProp(row, 'd45')) ? 0 : this.getDataAtRowProp(row, 'd45'))
                            var r20 = isNaN(this.getDataAtRowProp(row, 'r20')) ? 0 : this.getDataAtRowProp(row, 'r20');
                            var r40 = isNaN(this.getDataAtRowProp(row, 'r40')) ? 0 : this.getDataAtRowProp(row, 'r40');
                            var tr40 = 2 * (isNaN(this.getDataAtRowProp(row, 'r40')) ? 0 : this.getDataAtRowProp(row, 'r40'));
                            var oog20 = isNaN(this.getDataAtRowProp(row, 'oog20')) ? 0 : this.getDataAtRowProp(row, 'oog20');
                            var oog40 = isNaN(this.getDataAtRowProp(row, 'oog40')) ? 0 : this.getDataAtRowProp(row, 'oog40');
                            var toog40 = 2 * (isNaN(this.getDataAtRowProp(row, 'oog40')) ? 0 : this.getDataAtRowProp(row, 'oog40'));
                            var ri20 = isNaN(this.getDataAtRowProp(row, 'ri20')) ? 0 : this.getDataAtRowProp(row, 'ri20');
                            var ri40 = isNaN(this.getDataAtRowProp(row, 'ri40')) ? 0 : this.getDataAtRowProp(row, 'ri40');
                            var tri40 = 2 * (isNaN(this.getDataAtRowProp(row, 'ri40')) ? 0 : this.getDataAtRowProp(row, 'ri40'));

                            var im5_20 = isNaN(this.getDataAtRowProp(row, 'im51_20')) ? 0 : this.getDataAtRowProp(row, 'im51_20');
                            var im5_40 = isNaN(this.getDataAtRowProp(row, 'im51_40')) ? 0 : this.getDataAtRowProp(row, 'im51_40');
                            var tim5_40 = 2 * (isNaN(this.getDataAtRowProp(row, 'im51_40')) ? 0 : this.getDataAtRowProp(row, 'im51_40'));
                            var flexi_20 = isNaN(this.getDataAtRowProp(row, 'flexi20')) ? 0 : this.getDataAtRowProp(row, 'flexi20');
                            var flexi_40 = isNaN(this.getDataAtRowProp(row, 'flexi40')) ? 0 : this.getDataAtRowProp(row, 'flexi40');
                            var tflexi_40 = 2 * (isNaN(this.getDataAtRowProp(row, 'flexi40')) ? 0 : this.getDataAtRowProp(row, 'flexi40'));
                            var oogsl = 1 * (isNaN(this.getDataAtRowProp(row, 'oogsl')) ? 0 : this.getDataAtRowProp(row, 'oogsl'));
                            var Total = m20 + tm40 + tm45 + d20 + td40 + td45 + r20 + tr40 + oog20 + toog40 + ri20 + tri40 + oogsl + tim5_40 + tflexi_40 + im5_20 + flexi_20;
                            var totCont = m20 + m40 + m45 + d20 + r20 + oog20 + ri20 + ri40 + oogsl;
                            var total20 = m20 + d20 + r20 + oog20 + ri20;
                            var total40 = m40 + m45 + d40 + d45 + r40 + oog40 + ri40;
                            var totempty = m20 + m40 + m45;
                            var totladen = m20 + m40 + m45 + d20 + d40 + d45 + r20 + r40 + oog20 + oog40 + oogsl;
                            var totoogsl = oogsl;
                            // this.setDataAtCell(row, 30, Total);
                            this.setDataAtRowProp(rownum, 'totTues', Total, '');

                            // $scope.bookingRequest.tm20 = getTm20(m20)

                            pasteTotal += Total;
                            pasteCont += totCont;
                            pastetotal20 += total20;
                            pastetotal40 += total40;
                            pastetotempty += totempty;
                            pastetotladen += totladen;
                            pastetoogsl += totoogsl;

                            $scope.totals = pasteTotal;
                            $scope.twenty = pastetotal20;
                            $scope.fourty = pastetotal40;
                            $scope.laden = pastetotladen;
                            $scope.mdcont = pastetotempty;
                            $scope.totcont = pasteCont;

                            $scope.toogsl = pastetoogsl;

                            $scope.bookingRequest.tm20 = getpasteTm20('m20');
                            $scope.bookingRequest.tm40 = getpasteTm20('m40');
                            $scope.bookingRequest.tm45 = getpasteTm20('m45');
                            $scope.bookingRequest.td20 = getpasteTm20('d20');
                            $scope.bookingRequest.td40 = getpasteTm20('d40');
                            $scope.bookingRequest.td45 = getpasteTm20('d45');
                            $scope.bookingRequest.tr20 = getpasteTm20('r20');
                            $scope.bookingRequest.tr40 = getpasteTm20('r40');
                            $scope.bookingRequest.toogsl = getpasteTm20('oogsl');

                        }

                    }
                    function getpasteTm20(m20) {
                        var sum = 0;
                        angular.forEach(myData, function(dat, key) {
                            sum = sum + dat[m20];
                        });
                        return sum;
                    }
                    if (source === 'loadData') {
                        return;
                    } else {
                        var rownum = change[0][0];
                        if (change[0][1] == 'm20') {
                            $scope.bookingRequest.tm20 = getTm20(bookingHandson.getData(), 'm20');
                        }

                        if (change[0][1] == 'm40') {
                            $scope.bookingRequest.tm40 = getTm20(bookingHandson.getData(), 'm40');
                        }

                        if (change[0][1] == 'm45') {
                            $scope.bookingRequest.tm45 = getTm20(bookingHandson.getData(), 'm45');
                        }

                        if (change[0][1] == 'd20') {
                            $scope.bookingRequest.td20 = getTm20(bookingHandson.getData(), 'd20');
                        }

                        if (change[0][1] == 'd40') {
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                            var tDi40 = D40 + D45;
                            if (DH40 > tDi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'dh40', 0, 'loadData');
                                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.td40 = getTm20(bookingHandson.getData(), 'd40');
                            }

                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                            var tD4045 = D40 + D45;
                            if (DI40 > tD4045) {
                                bookingHandson.setDataAtRowProp(rownum, 'di40', 0);
                                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdi40 = getTm20('di40');
                            }
                        }

                        if (change[0][1] == 'd45') {
                            $scope.bookingRequest.td45 = getTm20(bookingHandson.getData(), 'd45');
                        }

                        if (change[0][1] == 'r20') {
                            $scope.bookingRequest.tr20 = getTm20(bookingHandson.getData(), 'r20');
                        }

                        if (change[0][1] == 'r40') {
                            $scope.bookingRequest.tr40 = getTm20(bookingHandson.getData(), 'r40');
                        }
                        if (change[0][1] == 'oog20') {
                            $scope.bookingRequest.toog20 = getTm20(bookingHandson.getData(), 'oog20');
                        }
                        if (change[0][1] == 'oog40') {
                            $scope.bookingRequest.toog40 = getTm20(bookingHandson.getData(), 'oog40');
                        }
                        if (change[0][1] == 'ri20') {
                            $scope.bookingRequest.tri20 = getTm20(bookingHandson.getData(), 'ri20');
                        }
                        if (change[0][1] == 'ri40') {
                            $scope.bookingRequest.tri40 = getTm20(bookingHandson.getData(), 'ri40');
                        }
                        if (change[0][1] == 'flexi20') {
                            $scope.bookingRequest.tflexi20 = getTm20(bookingHandson.getData(), 'flexi20');
                        }
                        if (change[0][1] == 'flexi40') {
                            $scope.bookingRequest.tflexi40 = getTm20(bookingHandson.getData(), 'flexi40');
                        }
                        if (change[0][1] == 'im51_20') {
                            $scope.bookingRequest.tim51_20 = getTm20(bookingHandson.getData(), 'im51_20');
                        }
                        if (change[0][1] == 'im51_40') {
                            $scope.bookingRequest.tim51_40 = getTm20(bookingHandson.getData(), 'im51_40');
                        }

                        if (change[0][1] == 'mh40') {

                            var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                            var M45 = bookingHandson.getDataAtRowProp(rownum, 'm45');
                            var MH40 = bookingHandson.getDataAtRowProp(rownum, 'mh40');
                            ;
                            var tmi40 = M40 + M45;
                            if (MH40 > tmi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'mh40', 0, 'loadData');
                                logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                            } else {
                                $scope.bookingRequest.tmh40 = getTm20(bookingHandson.getData(), 'mh40');
                            }
                        }
                        if (change[0][1] == 'dh40') {

                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                            ;
                            var tDi40 = D40 + D45;
                            if (DH40 > tDi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'dh40', 0, 'loadData');
                                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdh40 = getTm20(bookingHandson.getData(), 'dh40');
                            }
                        }
                        if (change[0][1] == 'rh40') {

                            var RH40 = bookingHandson.getDataAtRowProp(rownum, 'rh40');
                            var R4O = bookingHandson.getDataAtRowProp(rownum, 'r40');
                            ;
                            if (RH40 > R4O) {
                                bookingHandson.setDataAtRowProp(rownum, 'rh40', 0, 'loadData');
                                logger.logError("RH40 value should be less than or equal to R4O!");
                            } else {
                                $scope.bookingRequest.trh40 = getTm20(bookingHandson.getData(), 'rh40');
                            }
                        }
                        if (change[0][1] == 'di20') {

                            var DI20 = bookingHandson.getDataAtRowProp(rownum, 'di20');
                            var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                            if (DI20 > D20) {
                                bookingHandson.setDataAtRowProp(rownum, 'di20', 0, 'loadData');
                                logger.logError("DI20 value should be less than or equal to D20!");
                            } else {
                                $scope.bookingRequest.tdi20 = getTm20(bookingHandson.getData(), 'di20');
                            }
                        }

                        if (change[0][1] == 'di40') {

                            var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var tD4045 = D40 + D45;
                            if (DI40 > tD4045) {
                                bookingHandson.setDataAtRowProp(rownum, 'di40', 0, 'loadData');
                                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdi40 = getTm20(bookingHandson.getData(), 'di40');
                            }
                        }

                        /* New Validation added */

                        if (change[0][1] == 'di45') {

                            var DI45 = bookingHandson.getDataAtRowProp(rownum, 'di45');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var tD45 = D45;
                            if (DI45 > tD45) {
                                bookingHandson.setDataAtRowProp(rownum, 'di45', 0);
                                logger.logError("DI45 value should be less than or equal to D45!!");
                            } else {
                                $scope.bookingRequest.tDI45 = getTm20('di45');
                            }
                        }

                        if (change[0][1] == 'odo20') {

                            var ODO20 = bookingHandson.getDataAtRowProp(rownum, 'odo20');
                            var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                            if (ODO20 > D20) {
                                bookingHandson.setDataAtRowProp(rownum, 'odo20', 0);
                                logger.logError("ODO20 value should be less than or equal to D20!");
                            } else {
                                $scope.bookingRequest.todo20 = getTm20('odo20');
                            }
                        }

                        if (change[0][1] == 'odo40') {

                            var ODO40 = bookingHandson.getDataAtRowProp(rownum, 'odo40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            if (ODO40 > D40) {
                                bookingHandson.setDataAtRowProp(rownum, 'odo40', 0);
                                logger.logError("ODO40 value should be less than or equal to D40!");
                            } else {
                                $scope.bookingRequest.todo40 = getTm20('odo40');
                            }
                        }

                        if (change[0][1] == 'oogi20') {

                            var OOGI20 = bookingHandson.getDataAtRowProp(rownum, 'oogi20');
                            var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                            if (OOGI20 > OOG20) {
                                bookingHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                                logger.logError("OOGI20 value should be less than or equal to OOG20!");
                            } else {
                                $scope.bookingRequest.toogi20 = getTm20('oogi20');
                            }
                        }

                        if (change[0][1] == 'oogi40') {

                            var OOGI40 = bookingHandson.getDataAtRowProp(rownum, 'oogi40');
                            var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                            if (OOGI40 > OOG40) {
                                bookingHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                                logger.logError("OOGI40 value should be less than or equal to OOG40!");
                            } else {
                                $scope.bookingRequest.toogi40 = getTm20('oogi40');
                            }
                        }

                        if (change[0][1] == 'mi20') {

                            var MI20 = bookingHandson.getDataAtRowProp(rownum, 'mi20');
                            var M20 = bookingHandson.getDataAtRowProp(rownum, 'm20');
                            if (MI20 > M20) {
                                bookingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'loadData');
                                logger.logError("MI20 value should be less than or equal to M20!");
                            } else {
                                $scope.bookingRequest.tmi20 = getTm20(bookingHandson.getData(), 'mi20');
                            }
                        }

                        if (change[0][1] == 'mi40') {

                            var MI40 = bookingHandson.getDataAtRowProp(rownum, 'mi40');
                            var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                            if (MI40 > M40) {
                                bookingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'loadData');
                                logger.logError("MI40 value should be less than or equal to M40!");
                            } else {
                                $scope.bookingRequest.tmi40 = getTm20(bookingHandson.getData(), 'mi40');
                            }
                        }

                        if (change[0][1] == 'slotShortName') {
                            var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', slot, 'loadData');

                        }

//                        if (change[0][1] == 'pod') {
//
//                            var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
//                            var podValue = pod.split('-');
//
//                            bookingHandson.setDataAtRowProp(rownum, 'fpod', podValue[1], 'loadData');
//                        }

                        if (change[0][1] == 'weight') {
                            $scope.fetchOnChangeSlot(copyslotarray, bookingsplitteus);

                        }

                        if (change[0][1] == 'mlo') {
                            bookingHandson.setDataAtRowProp(rownum, 'invoiceToShort', '', 'loadData');
                            
                            var tempSlot= bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            var tempSubSlot= bookingHandson.getDataAtRowProp(rownum, 'subslotShortName');
                            if(utilsService.isUndefinedOrNull(tempSlot) || utilsService.isUndefinedOrNull(tempSubSlot)){
                                bookingHandson.setDataAtRowProp(rownum, 'slotShortName', 'MARSALINER', 'loadData');
                                bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', 'MARSALINER', 'loadData');    
                            }
                            
                            /*bookingHandson.setDataAtRowProp(rownum, 'slotShortName', 'SSF', 'loadData');
                            bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', 'SSF', 'loadData');*/
                            var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                            var teus = bookingHandson.getDataAtRowProp(rownum, 'totTues');
                            var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                            copycustomerarray.customer = ml;
                            copycustomerarray.weight = wt;
                            copycustomerarray.tues = teus;
                            customerarray.push(copycustomerarray);
                            $scope.fetchOnChangePriority(customerarray);

                        }
                        var oogsl = bookingHandson.getDataAtRowProp(rownum, 'oogsl');
                        var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                        var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                        var special = bookingHandson.getDataAtRowProp(rownum, 'special');
                        if(special!='HALF HEIGHT' &&  special!='OVERWEIGHT UNITS' &&  special!='DAMAGED UNIT' && special!='REEFER+OOG'){
                        if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)  ) {
                            if (change[0][1] == 'oogsl') {

                                if (oogsl != 0) {

                                    bookingHandson.setDataAtRowProp(rownum, 'oogsl', 0, 'loadData');
                                    logger.logError("Please enter values for OOG20 and OOG40");
                                    return false;
                                } else {
                                    $scope.bookingRequest.toogsl = getTm20(bookingHandson.getData(), 'oogsl');
                                }
                            }

                        } else {
                            if (change[0][1] == 'oogsl') {
                                $scope.bookingRequest.toogsl = getTm20(bookingHandson.getData(), 'oogsl');
                            }
                        }

                        if (OOG20 == 0 && OOG40 == 0  ) {

                            bookingHandson.setDataAtRowProp(rownum, 'oogsl', 0, 'loadData');
                        }
                        }
                        if (change[0][1] == 'pol' || change[0][1] == 'pod') {
                            var voyageId = sharedProperties.getObject();
                            var seqofpod, seqofpol;
                            var pol = bookingHandson.getDataAtRowProp(rownum, 'pol');
                            var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
                            seqofpol = pol.split('-');
                            if (!utilsService.isUndefinedOrNull(pod)) {
                                seqofpod = pod.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pod)) {
                                seqofpol = pol.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                                if (Number(seqofpol[0]) > Number(seqofpod[0])) {
                                    logger.logError("POD SEQ should be greater than POL SEQ!");
                                }
                                if ((pol == pod)) {
                                    logger.logError("POL and POD values should be different!");
                                }
                                if (seqofpol[1] == undefined) {
                                    logger.logError("Please select a valid pol.");
                                }
                                if (seqofpod[1] == undefined) {
                                    logger.logError("Please select a valid pod.");
                                }
                            }

                            if (pol != "" && pod != "" && pol != undefined && pod != undefined) {
                                var url = 'booking/request/fetchvesselcapacity?pol=' + pol + '&pod=' + pod + '&voyageId=' + voyageId;

                            }
                        }
                        var rlen = bookingHandson.countRows();
                        var a = 0, total = 0, weight = 0, w = 0;
                        var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0, toogsl = 0;
                        for ( var i = 0; i < rlen; i++) {
                            a = 0;
                            w = 0;
                            if (rownum == i) {
                                a = bookingTotalService.getBookingTotalTues(bookingHandson, i);
                                bookingHandson.setDataAtRowProp(rownum, 'totTues', a, 'loadData')
                            }
                            var fulltotal = bookingTotalService.getFullTotal(bookingHandson, i);
                            w = bookingTotalService.getRowWeight(bookingHandson, i);
                            tw = bookingTotalService.getRowTotal20Weight(bookingHandson, i);
                            fw = bookingTotalService.getRowTotal40Weight(bookingHandson, i);
                            ld = bookingTotalService.getLoadingWeight(bookingHandson, i);
                            md = bookingTotalService.getEmptyContainers(bookingHandson, i);
                            cont = bookingTotalService.getContainer(bookingHandson, i);

                            total += fulltotal;
                            toogsl += oogsl
                            weight += w;
                            twenty += tw;
                            fourty += fw;
                            laden += ld;
                            mdcont += md;
                            totcont += cont;
                            $scope.totals = total;
                            $scope.toogsl = toogsl;
                            $scope.totalutilized = $scope.totals;
                            $scope.weight = weight;
                            $scope.twenty = twenty;
                            $scope.fourty = fourty;
                            $scope.laden = laden;
                            $scope.mdcont = mdcont;
                            $scope.totcont = totcont;
                            $scope.$digest();
                            if (bookingsplitteus.length == 0 && bookingHandson.getDataAtRowProp(i, 'slotShortName') != null) {
                                var jsonbookspl = {
                                    slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                                    total : fulltotal,
                                    weight : w
                                }
                                bookingsplitteus.push(jsonbookspl);
                            } else if (bookingsplitteus.length > 0 && bookingHandson.getDataAtRowProp(i, 'slotShortName') != '' && bookingHandson.getDataAtRowProp(i, 'slotShortName') != null) {
                                var obj = [];
                                obj = $filter('filter')(bookingsplitteus, {
                                    slot : bookingHandson.getDataAtRowProp(i, 'slotShortName')
                                });
                                if (obj != undefined && obj.length > 0) {
                                    var totalspli = fulltotal;
                                    var weightspli = w;
                                    var jsonbookspl = {
                                        slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                                        total : totalspli,
                                        weight : weightspli
                                    }
                                    var removearr = [];
                                    removearr = bookingsplitteus.filter(function(el) {
                                        return el.slot !== bookingHandson.getDataAtRowProp(i, 'slotShortName');
                                    });
                                    removearr.push(jsonbookspl);
                                    bookingsplitteus = removearr;
                                } else {
                                    var jsonbookspl = {
                                        slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                                        total : fulltotal,
                                        weight : w
                                    }
                                    bookingsplitteus.push(jsonbookspl);
                                }

                            }

                        }
                    }

                    function getTm20(myData, m20) {
                        var sum = 0;
                        angular.forEach(myData, function(dat, key) {
                            sum = sum + dat[m20];
                        });
                        return sum;
                    }

                    var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                    var teus = $scope.totalutilized;
                    var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                    copyslotarray.slot = slot;
                    copyslotarray.weight = wt;
                    copyslotarray.tues = teus;

                    if (slotarray.slot == slot) {

                    } else {
                        slotarray.push(slotarray);
                    }

                    $scope.fetchOnChangeSlot(copyslotarray, bookingsplitteus);

                    var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                    var teus = $scope.totalutilized;
                    var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                    copycustomerarray.customer = ml;
                    copycustomerarray.weight = wt;
                    copycustomerarray.tues = teus;
                    customerarray.push(copycustomerarray);
                    $scope.fetchOnChangePriority(customerarray);

                },
                afterRender : function() {
                    $scope.graph(bookingHandson);

                }
            });
        }

        $scope.fetchOnChangePriority = function(customerarray) {

            for ( var i = 0; i < customerarray.length; i++) {
                angular.forEach($scope.priorityList, function(value, key) {
                    if (value.customer == customerarray[i].customer) {
                        value.priorityutilteus = customerarray[i].tues;
                        value.priorityutilweight = customerarray[i].weight;

                        var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.priorityutilpercentage = newnumber + '%';
                        } else {
                            value.priorityutilpercentage = 0;
                        }

                    }

                });
            }

        }

        $scope.getpayer = function(ml) {
            var url = 'booking/request/fetchpayerCode?ml=' + ml;
            $http.post(url).success(function(data) {
                $scope.payerlist = data;

                angular.forEach(data, function(value, key) {
                    if (value.mloshort == ml) {
                        $scope.hansonpayer.push(value.invoiceToShort);
                    }
                })

            });

        }

        $scope.fetchOnChangeSlot = function(slotarray, bookingsplitteus) {
            var totalUtil = 0;
            for ( var i = 0; i < bookingsplitteus.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    if (value.slotName == bookingsplitteus[i].slot) {

                        $scope.allocationList[key].slotutilteus = bookingsplitteus[i].total;
                        value.slotutilteus = bookingsplitteus[i].total;
                        $scope.allocationList[key].slotutilweight = bookingsplitteus[i].weight;

                        totalUtil += value.slotutilteus;

                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.slotutilpercentage = newnumber + '%';
                        } else {
                            value.slotutilpercentage = 0;
                        }

                        // weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }

                    }

                });
            }
            if ($scope.totals > 0) {
                $scope.totalutilized = $scope.totals;

            } else {
                $scope.totalutilized = 0;
            }

        }

        $("#addRow").click(function(e) {
            var gtdata = bookingHandson.getData();
            bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
            bookingHandson.render();
        });

        $("#deleteRow").click(function() {
            var $container = $("#bookingRequestHandson");
            var data = bookingHandson.getData();
            var count=0;
            var tmpDelete ='';
            var startIndex = 0;
            if (data.length > 1) {
                var obj = $filter('filter')(data, {
                    defaultcheckBoxId : true
                },true);
                
                if(obj!=undefined && obj.length>0){
                    return $scope.alertMessage(obj.length, 1);
                }
                
//                for(var c=data.length-1;c>=0;c--){
//                    if(data[c].defaultcheckBoxId==true){
////                        if(count == 0){
////                            startIndex = c;
////                        }
//                        bookingHandson.alter('remove_row',c );
//                        count++;
//                       
////                        if(tmpDelete==''){
////                            tmpDelete=c;
////                        }else{
////                            tmpDelete=tmpDelete+','+c;
////                        }
//                    }
//                }
//                bookingHandson.alter('remove_row',tmpDelete );
            }
           
           // bookingHandson.alter('remove_row',startIndex,2 );
            if(count<1){
                logger.logError("Please select the rows to be deleted");
            }
        });
        function getediTm20(myObject, m20) {
            var sum = 0;
            angular.forEach(myObject.bookingRequest, function(dat, key) {
                sum = sum + dat[m20];
            });
            return sum;
        }
        $scope.getEditAddValues = function(myObject) {
            if (typeof myObject.bookingRequestHeader != "undefined" && $scope.pol != undefined) {
                $scope.bookingRequest.bookReqDt = myObject.bookingRequestHeader.bookReqDt;
                $scope.bookingRequest.bookingRequestNo = myObject.bookingRequestHeader.bookingRequestNo;
                $scope.bookingRequest.vesselId = myObject.bookingRequestHeader.vesselId;
                $scope.bookingRequest.moves = myObject.bookingRequestHeader.moves;
                $scope.getVoyageOnEdit($scope.bookingRequest.vesselId, myObject.bookingRequestHeader.voyageNo);
                $scope.bookingRequest.voyageNo = myObject.bookingRequestHeader.voyageNo;
                $scope.bookingRequest.sectorId = myObject.bookingRequestHeader.sectorId;
                $scope.vesselcapacity = myObject.bookingRequestHeader.vesselCapacity;
                $scope.totalallocation = myObject.bookingRequestHeader.vesselCapacity;
                $scope.onChangePriorityAndSlotEdit($scope.bookingRequest.vesselId, $scope.bookingRequest.sectorId, $scope.bookingRequest.bookReqDt, myObject.bookingRequest);
                $scope.slotheader = myObject.portsSplitList.slotSet;
                $scope.slotReportList = myObject.portsSplitList.resultList;
                $scope.bookingRequest.isEdit = myObject.bookingRequestHeader.isEdit;
                $scope.loadHandsonTable();
                bookingHandson.loadData([]);

                /*
                 * for (var k = 0; k < myObject.bookingRequest.length; k++) {
                 * var mlo = myObject.bookingRequest[k].mlo;
                 * $scope.getpayer(mlo); }
                 */

                for ( var k = 0; k < myObject.bookingRequest.length; k++) {
                    copyslotarray.slot = myObject.bookingRequest[k].slot;
                    copyslotarray.weight = myObject.bookingRequest[k].weight;
                    copyslotarray.tues = myObject.bookingRequest[k].totTues;

                    slotarray.push(copyslotarray);
                }

                for ( var k = 0; k < myObject.bookingRequest.bookingsplitteuslength; k++) {
                    copycustomerarray.customer = myObject.bookingRequest[k].mlo;
                    copycustomerarray.weight = myObject.bookingRequest[k].weight;
                    copycustomerarray.tues = myObject.bookingRequest[k].totTues;
                    customerarray.push(copycustomerarray);
                }

                bookingHandson.loadData(myObject.bookingRequest);
                
                $timeout(function() {
                    var rowData = bookingHandson.getData();
                    for (var i = 0; i < rowData.length; i++) {
                        if (rowData[i].invoiceToShort) {
                            $scope.fetchPayerDetails(rowData[i].invoiceToShort, i);
                        }
                    }
                }, 500);
            }

            // Add this function to your controller
            $scope.fetchPayerDetails = function(payerCode, row) {
                $http.get('booking/request/getPayerDetails?payerCode=' + encodeURIComponent(payerCode))
                .success(function(response) {
                    if (response) {
                        var typeMap = { 'P': 'Prior Loading', 'C': 'Credit', 'D': 'Deposit Cheque' };
                        bookingHandson.setDataAtRowProp(row, 'payerLocation', response.payer_location || '', 'loadData');
                        bookingHandson.setDataAtRowProp(row, 'payerType', typeMap[response.payer_type] || response.payer_type || '', 'loadData');
                        bookingHandson.setDataAtRowProp(row, 'payerEmail', response.payer_email || '', 'loadData');
                    }
                });
                
                var rlen = bookingHandson.countRows();
                var a = 0, total = 0, weight = 0, w = 0;
                var toogsl = 0, twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0, oogsl = 0;
                for ( var i = 0; i < rlen; i++) {

                    a = bookingTotalService.getBookingTotalTues(bookingHandson, i);
                    bookingHandson.setDataAtRowProp(i, 'totTues', a, 'loadData');

                    var fulltotal = bookingTotalService.getFullTotal(bookingHandson, i);
                    // console.log(i+"totTues"+fulltotal);
                    w = bookingTotalService.getRowWeight(bookingHandson, i);
                    tw = bookingTotalService.getRowTotal20Weight(bookingHandson, i);
                    fw = bookingTotalService.getRowTotal40Weight(bookingHandson, i);
                    ld = bookingTotalService.getLoadingWeight(bookingHandson, i);
                    md = bookingTotalService.getEmptyContainers(bookingHandson, i);
                    cont = bookingTotalService.getContainer(bookingHandson, i);

                    total += a;
                    toogsl += oogsl
                    weight += w;
                    twenty += tw;
                    fourty += fw;
                    laden += ld;
                    mdcont += md;
                    totcont += cont;
                    $scope.toogsl = toogsl;
                    $scope.totals = total;
                    $scope.totalutilized = $scope.totals;
                    $scope.weight = weight;
                    $scope.twenty = twenty;
                    $scope.fourty = fourty;
                    $scope.laden = laden;
                    $scope.mdcont = mdcont;
                    $scope.totcont = totcont;

                    $scope.bookingRequest.tm20 = getediTm20(myObject, 'm20');
                    $scope.bookingRequest.tm40 = getediTm20(myObject, 'm40');
                    $scope.bookingRequest.tm45 = getediTm20(myObject, 'm45');
                    $scope.bookingRequest.tr20 = getediTm20(myObject, 'r20');
                    $scope.bookingRequest.tr40 = getediTm20(myObject, 'r40');
                    $scope.bookingRequest.td20 = getediTm20(myObject, 'd20');
                    $scope.bookingRequest.td40 = getediTm20(myObject, 'd40');
                    $scope.bookingRequest.td45 = getediTm20(myObject, 'd45');
                    $scope.bookingRequest.toog20 = getediTm20(myObject, 'oog20');
                    $scope.bookingRequest.toog40 = getediTm20(myObject, 'oog40');
                    $scope.bookingRequest.toogsl = getediTm20(myObject, 'oogsl');
                    $scope.bookingRequest.tri20 = getediTm20(myObject, 'ri20');
                    $scope.bookingRequest.tri40 = getediTm20(myObject, 'ri40');
                    $scope.bookingRequest.tmh40 = getediTm20(myObject, 'mh40');
                    $scope.bookingRequest.tdh40 = getediTm20(myObject, 'dh40');
                    $scope.bookingRequest.trh40 = getediTm20(myObject, 'rh40');
                    $scope.bookingRequest.tdi20 = getediTm20(myObject, 'di20');
                    $scope.bookingRequest.tdi40 = getediTm20(myObject, 'di40');

                    $scope.bookingRequest.tdi45 = getediTm20(myObject, 'di45');

                    $scope.bookingRequest.tmi20 = getediTm20(myObject, 'mi20');
                    $scope.bookingRequest.tmi40 = getediTm20(myObject, 'mi40');

                    $scope.bookingRequest.todo20 = getediTm20(myObject, 'odo20');
                    $scope.bookingRequest.todo40 = getediTm20(myObject, 'odo40');

                    $scope.bookingRequest.toogi20 = getediTm20(myObject, 'oogi20');
                    $scope.bookingRequest.toogi40 = getediTm20(myObject, 'oogi40');

                    $scope.bookingRequest.tflexi20 = getediTm20(myObject, 'flexi20');
                    $scope.bookingRequest.tflexi40 = getediTm20(myObject, 'flexi40');
                    $scope.bookingRequest.tim51_20 = getediTm20(myObject, 'im51_20');
                    $scope.bookingRequest.tim51_40 = getediTm20(myObject, 'im51_40');

                    bookingHandson.updateSettings({
                        cells : function(row, col, prop) {
                            var cellProperties = {};
                            var rowObj = bookingHandson.getData()[row];
                            if (typeof rowObj != "undefined") {
                                if (bookingHandson.getData()[row]['approvedBy'] === 'Y' && col != 0) {
                                    cellProperties.readOnly = true;
                                }
                            	if (bookingHandson.getData()[row]['proformaReciptNo'] != null && bookingHandson.getData()[row]['proformaReciptNo'] != undefined && bookingHandson.getData()[row]['proformaReciptNo'] != 'N' && col != 0) {
                                	//cellProperties.readOnly = true;
                            	}
                            }
                            return cellProperties;
                        }
                    });
                }
                var gtdata = bookingHandson.getData();

                for ( var i = 0; i < 15; i++) {
                    if($scope.pol.length == 1){
                        var pol=$scope.pol[0];
                        var json = bookingTotalService.getBookingJsonForOnePol(pol);
                    }else{
                        var json = bookingTotalService.getBookingJson();
                    }
            

                    // fetch available booking and append empty rows with this
                    if (gtdata != null && gtdata != undefined) {
                        gtdata.push(json);
                    } else {
                        gtdata = [];
                        gtdata.push(json);
                    }

                }
                $scope.onloadList = gtdata;
                bookingHandson.loadData($scope.onloadList);
                
                
               // bookingHandson.alter('insert_row', parseInt(gtdata.length), 15);
                bookingTotalService.initBookingTotalData(bookingHandson);
                bookingTotalService.getMloInit(bookingHandson);
                /*
                 * }).error(function(datas) { });
                 */
            }

        }
        $scope.getEditAddValues(myObject);

        ///////////context menu delete call////////////////
        $scope.contextDelete = function(index,amount){
            var isDefault = false;
            var dataVal = angular.copy(bookingHandson.getData());
            ngDialog.openConfirm().then(function() {
                if (dataVal[index].bookingDetailId != "" && dataVal[index].bookingDetailId != undefined) {
            if (dataVal[index].approvedBy != 'Y') {
                var bookingDetailId = dataVal[index].bookingDetailId;
                var BookingRequestResultBean = {
                    "bookingDetailId" : bookingDetailId,
                    "bookingReqId" : $scope.bookingReqId
                }
                var url = 'booking/request/checkTranshipmentBookingExsists?bookingReqDtlId=' + bookingDetailId;
                $http.post(url).success(function(data) {
                    if (data == true) {
                        var message = "Next level Transhipment Booking is available, can't delete this Booking Request";
                        $scope.openNgConform(message);
                    } else {
                        var deleteurl = 'booking/request/deleteBookingRequest';
                        $http.post(deleteurl, BookingRequestResultBean).success(function(result) {
                            console.log(result);
                            if (result) {
                                bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                                dataVal.splice(index, amount);
                                bookingHandson.loadData(dataVal);
                                isDefault = true;
                                if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                    $scope.bookingRequest.bookingRequestNo = '';
                                }
                                logger.logSuccess("Booking Request Deleted successfully");
                                // For Hit the onchange while
                                // deleted row
                                $scope.reloadGrid();
                            } else {
                                logger.logError("Booking Request Not Deleted");
                            }
                        });
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                var message = "Next level Transhipment Booking Or Loading is available, can't delete this Booking Request";
                $scope.openNgConform(message);
                bookingHandson.loadData(dataVal);
            }
                } else {
                    bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                    dataVal.splice(index, amount);
                    bookingHandson.loadData(dataVal);
                    if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                        $scope.bookingRequest.bookingRequestNo = '';
                    }
                }
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
                bookingHandson.loadData(dataVal);
            });
            return isDefault
        }
///////////context menu delete call end////////////////
        
        $scope.alertMessage = function(index, amount) {
            var dataVal = angular.copy(bookingHandson.getData());
            var isDefault = false;
            // For Single Delete
            debugger;
            if (amount === 1) {
                ngDialog.openConfirm().then(function() {
                    if (dataVal != undefined) {
                        debugger;
                        for(var c=dataVal.length-1;c>=0;c--){
                            (function(c) {
                            if(dataVal[c].defaultcheckBoxId==true){
                                index=c;    
                        if (dataVal[c].bookingDetailId != "" && dataVal[c].bookingDetailId != undefined) {
                            if (dataVal[c].approvedBy != 'Y') {
                                var bookingDetailId = dataVal[c].bookingDetailId;
                                var BookingRequestResultBean = {
                                    "bookingDetailId" : bookingDetailId,
                                    "bookingReqId" : $scope.bookingRequest.bookingRequestNo
                                }
                                var url = 'booking/request/checkTranshipmentBookingExsists?bookingReqDtlId=' + bookingDetailId;
                                $http.get(url).success(function(data) {
                                    if (data == true) {
                                        var message = "Next level Transhipment Booking is available, can't delete this Booking Request";
                                        $scope.openNgConform(message);
                                    } else {
                                        var deleteurl = 'booking/request/deleteBookingRequest';
                                        $http.post(deleteurl, BookingRequestResultBean).success(function(result) {
                                            console.log(result);
                                            if (result) {
                                                bookingTotalService.clearDeleteRecords(bookingHandson, c, amount);
                                                dataVal.splice(c, amount);
                                                bookingHandson.loadData(dataVal);
                                                if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                                    $scope.bookingRequest.bookingRequestNo = '';
                                                }
                                                logger.logSuccess("Booking Request Deleted successfully");
                                                // For Hit the onchange while
                                                // deleted row
                                                $scope.reloadGrid();
                                            } else {
                                                logger.logError("Booking Request Not Deleted");
                                            }
                                        });
                                    }
                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                            } else {
                                var message = "Next level Transhipment Booking Or Loading is available, can't delete this Booking Request";
                                $scope.openNgConform(message);
                            }
                        } else {
                            bookingTotalService.clearDeleteRecords(bookingHandson, c, amount);
                            dataVal.splice(c, amount);
                            bookingHandson.loadData(dataVal);
                            if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                $scope.bookingRequest.bookingRequestNo = '';
                            }
                        }

                    }
                            })(c);         
                }}

                }, function(reason) {
                    console.log('Modal promise rejected. Reason: ', reason);
                    bookingHandson.loadData(dataVal);
                });
            }
            // For Multi Delete
            else {
                var deleteList = bookingTotalService.deleteBookingRequest(bookingHandson, index, amount);
                if (deleteList.length > 0) {
                    var objWholeData = {
                        'bookingRequestHeader' : $scope.bookingRequest,
                        'bookingRequest' : deleteList
                    };
                    ngDialog.openConfirm().then(function() {
                        if (dataVal != undefined) {
                            var deleteurl = 'booking/request/deleteAllBookingRequest';
                            $http.post(deleteurl, objWholeData).success(function(result) {
                                console.log(result);
                                if (result.success) {
                                    if (result.bookingRequest.length === 0) {
                                        bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                                        dataVal.splice(index, amount);
                                        bookingHandson.loadData(dataVal);
                                        if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                            $scope.bookingRequest.bookingRequestNo = '';
                                        }
                                    } else {
                                        for ( var h = 0; h < result.bookingRequest.length; h++) {
                                            var obj = result.bookingRequest[h];
                                            var selectedItem = $filter('filter')(dataVal, {
                                                mlo : obj.mlo
                                            }, true)[0];
                                            var index = dataVal.indexOf(selectedItem);
                                            if (index != -1) {
                                                bookingTotalService.clearDeleteRecords(bookingHandson, index, 1);
                                                dataVal.splice(index, 1);
                                            }
                                        }
                                        if (result.transMloList.length > 0) {
                                            var message = "Next level Transhipment Booking is available, can't delete these Booking Request(s)";
                                            message += result.transMloList;
                                            $scope.openNgConform(message);
                                        }
                                        bookingHandson.loadData(dataVal);
                                    }
                                    logger.logSuccess("Booking Request Deleted successfully");
                                    $scope.reloadGrid();
                                } else {
                                    logger.logError("Booking Request Not Deleted");
                                    bookingHandson.loadData(dataVal);
                                }
                            });
                        }

                    }, function(reason) {
                        console.log('Modal promise rejected. Reason: ', reason);
                        bookingHandson.loadData(dataVal);
                    });
                } else {
                    var message = "Please Select the Booking which is not loaded.";
                    $scope.openNgConform(message);
                    bookingHandson.loadData(dataVal);
                }
            }
            return isDefault;
        }

        $scope.reloadGrid = function() {
            var rlen = bookingHandson.countRows();
            var m20 = isNaN(bookingHandson.getDataAtCell(rlen - 1, 7)) ? 0 : bookingHandson.getDataAtCell(rlen - 1, 7);
            if (m20 == null) {
                bookingHandson.setDataAtCell(rlen - 1, 7, 0, 'edit');
            } else {
                bookingHandson.setDataAtCell(rlen - 1, 7, m20, 'edit');
            }
        }

        $scope.openNgConform = function(message) {
            $scope.view = message;
            ngDialog.openConfirm({
                template : 'quotation',
                scope : $scope
            }).then(function(value) {
            });
        }

        $scope.saveBooking = function(bookingRequestForm, bookingRequest) {
            $('#add,#update').attr('disabled', true);
            $scope.bookingRequest.bookReqDt = bookingRequest.bookReqDt;
            var isValid = true;
            var warningMsg = "";
            var errorPropMsg = {};
//            var detailList = bookingHandson.getData();
//            if (utilsService.isUndefinedOrNull(detailList[0].mlo) || utilsService.isUndefinedOrNull(detailList[0].pol) || utilsService.isUndefinedOrNull(detailList[0].pod) && utilsService.isUndefinedOrNull(detailList[0].slotShortName) && utilsService.isUndefinedOrNull(detailList[0].totTues) && utilsService.isUndefinedOrNull(detailList[0].stackCode)) {
//
//                warningMsg = "<li>Please create a Booking!</li>";
//                isValid = false;
//            }
            
            var allGridData = bookingHandson.getData();
            var detailList = [];
            
            for (var i = 0; i < allGridData.length; i++) {
                var row = allGridData[i];
                
                // Check if the user actually entered ANY data in this row
                var hasMlo = row.mlo != null && String(row.mlo).trim() !== '';
                var hasPod = row.pod != null && String(row.pod).trim() !== '';
                var hasTeus = row.totTues != null && row.totTues > 0;
                var hasWeight = row.weight != null && row.weight > 0;
                
                // If the row has ANY of these, the user interacted with it.
                if (hasMlo || hasPod || hasTeus || hasWeight) {
                    row.originalRowIndex = i + 1; // Remember the actual UI row number for errors
                    detailList.push(row);
                }
            }

            if (detailList.length === 0) {
                warningMsg = "<li>Please create at least one valid Booking!</li>";
                isValid = false;
            }

            for ( var objVoyage in detailList) {
                var mlo = detailList[objVoyage].mlo;
                var pol = detailList[objVoyage].pol;
                var pod = detailList[objVoyage].pod;
                var slot = detailList[objVoyage].slotShortName;
                var subSlot = detailList[objVoyage].subslotShortName;
                var total = detailList[objVoyage].totTues;
                var stack = detailList[objVoyage].stackCode;
                var wo = detailList[objVoyage].wo;
                var oog20 = detailList[objVoyage].oog20;
                var oog40 = detailList[objVoyage].oog40;
                var oogsl = detailList[objVoyage].oogsl;
                var weight = detailList[objVoyage].weight;
                var special = detailList[objVoyage].special;
                var stack = detailList[objVoyage].stackCode;
                var shipment = detailList[objVoyage].shipment;
                var fpod = detailList[objVoyage].fpod;
                var rowNum = "Row " + detailList[objVoyage].originalRowIndex + " :";
                var errorArr = [];
                
                // STRICT MANDATORY CHECKS
                if (utilsService.isUndefinedOrNull(pod) || String(pod).trim() === '') {
                    errorArr.push("Please select POD");
                    isValid = false;
                }
                if (utilsService.isUndefinedOrNull(mlo) || String(mlo).trim() === '') {
                    errorArr.push("Please select MLO");
                    isValid = false;
                }
//                var rowNum = "Row " + (Number(objVoyage) + 1) + " :";
//                var errorArr = [];
                var podSeq, polSeq;
             // --- HIGHLIGHT: ADDED PAYER TYPE & EMAIL VARIABLES ---
                var payerType = detailList[objVoyage].payerType;
                var payerEmail = detailList[objVoyage].payerEmail;
                // -----------------------------------------------------
                if (!utilsService.isUndefinedOrNull(pod)) {
                    podSeq = pod.split('-');
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    polSeq = pol.split('-');
                }
                if (!utilsService.isUndefinedOrNull(stack)) {
                    stack = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(stack)) {
                    stack = '';
                }
                if (!utilsService.isUndefinedOrNull(shipment)) {
                    shipment = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(shipment)) {
                    shipment = '';
                }
                if (total == 0 || total == null && mlo != null) {
                    total = bookingTotalService.getBookingTotalTues(bookingHandson, Number(objVoyage));
                    bookingHandson.setDataAtRowProp(Number(objVoyage), 'totTues', total, 'loadData');
                }

                if ((mlo == 'HAP' || mlo == 'HAPAGDXB') && wo == '' && slot == 'MARSALINER' && subSlot == 'MARSALINER') {
                    errorArr.push("Please enter value in WO column, If not yet announced, enter 'TBA' for the Mlo:" + mlo);
                    // warningMsg = "<li>Please Enter Value in WO!</li>";
                    isValid = false;

                }

                // specially for mlo
                if (!utilsService.isUndefinedOrNull(pol) || !utilsService.isUndefinedOrNull(pod) || !utilsService.isUndefinedOrNull(slot) || !utilsService.isUndefinedOrNull(stack)) {

                    if (total != 0 && total != null && utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO");
                        // warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }

                }
                // for ports
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(stack)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'JAL' || polv[1] == 'JEB' || polv[1] == 'JA3') && (slot == 'MARSALINER')) {
                        errorArr.push("Please select Stack for the Mlo :" + mlo);
                        // warningMsg = "<li>Please select Stack!</li>";
                        isValid = false;
                    }
                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pol)) {
                    errorArr.push("Please select POL for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select POL</li>";
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pod)) {
                    errorArr.push("Please select POD for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select POD</li>";
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(slot)) {
                    errorArr.push("Please select SLOT for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select SLOT</li>";
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && mlo != 'NLC') {
                    if (total == 0) {
                        errorArr.push("Please fill containers value for the Mlo :" + mlo);
                        // warningMsg = "<li>Please fill value for
                        // containers!</li>";
                        isValid = false;
                    }

                }

                if (total != 0 && total != null) {
                    if (utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO ");
                        // warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }
                }
                
             // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL START ---
                if (payerType === 'Prior Loading' && (utilsService.isUndefinedOrNull(payerEmail) || String(payerEmail).trim() === '')) {
                    errorArr.push("The payer does not have an email for Prior Loading, so unable to generate proforma invoice for the Mlo: " + mlo);
                    isValid = false;
                }
                // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL END ---
                if (weight == 0 || weight == null) {
                    if (!utilsService.isUndefinedOrNull(mlo) && mlo != 'NLC') {
                        errorArr.push("Please Enter Value in Weight for the Mlo: " + mlo);
                        // warningMsg = "<li>Please Enter value in
                        // Weight!</li>";
                        // isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(oog20) || !utilsService.isUndefinedOrNull(oog40)) {
                    if (oog20 != 0 || oog40 != 0) {
                        // if (utilsService.isUndefinedOrNull(oogsl) || oogsl ==
                        // 0) {
                        if ((utilsService.isUndefinedOrNull(oogsl) || oogsl == 0) && special != "Nil Slot Loss" && special != "DAMAGED UNIT" && special!='REEFER+OOG') {
                            errorArr.push("Please fill SlotLoss Value for the Mlo: " + mlo);
                            // warningMsg = "<li>Please fill SlotLoss Value for
                            // the Mlo: "+mlo+"</li>";
                            isValid = false;
                        }
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                    if (Number(polSeq[0]) > Number(podSeq[0])) {
                        errorArr.push("POD SEQ should be greater than POL SEQ for the Mlo: " + mlo);
                        // warningMsg = "<li>POD SEQ should be greater than POL
                        // SEQ!</li>";
                        isValid = false;
                    }
                    if ((pol == pod)) {
                        errorArr.push("POL and POD values should be different for the Mlo: " + mlo);
                        // warningMsg = "<li>POL and POD values should be
                        // different!</li>";
                        isValid = false;
                    }
                    if (podSeq[1] == undefined) {
                        errorArr.push("Please select a valid pod for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pod.</li>";
                        isValid = false;
                    }
                    if (polSeq[1] == undefined) {
                        errorArr.push("Please select a valid pol for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pol.</li>";
                        isValid = false;
                    }
                }

                if (!utilsService.isUndefinedOrNull(pol)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'AEJE1' || polv[1] == 'AEJE2' || polv[1] == 'AEJE3') && shipment == 'CY/FO' && stack == '') {
                        if (!utilsService.isUndefinedOrNull(mlo)) {
                            errorArr.push("Please select the stack for the Mlo: " + mlo);
                            // warningMsg = "<li>Please select the stack for
                            // "+mlo+".</li>";
                            isValid = false;
                        }
                    }
                }
                if (errorArr.length > 0) {
                    errorPropMsg[rowNum] = errorArr;
                }
                /*
                 * if(!utilsService.isUndefinedOrNull(pod) &&
                 * !utilsService.isUndefinedOrNull(fpod)){ if(pod != fpod &&
                 * utilsService.isUndefinedOrNull(stack)){ warningMsg = "<li>Please
                 * select stack.</li>"; isValid = false; } }
                 */

            }

            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : detailList
            };

            if (isValid) {
                if (warningMsg.length > 1) {
                    logger.logError("\n" + warningMsg);
                }
                var myURL = 'booking/request/updatebookingRequest';
                $http({
                    url : myURL,
                    data : objWholeData,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (!data.success) {
                        $('#add,#update').attr('disabled', false);
                        var errorData = '';
                        if (data.errorList != undefined) {
                            if (data.errorList.length > 0) {
                                for ( var i = 0; i < data.errorList.length; i++) {
                                    errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                                }
                            }
                        }
                        logger.logError(errorData);
                    } else {
                        $('#add,#update').attr('disabled', false);
                        logger.logSuccess("Updated Successfully!");

                        if ($scope.bookingRequest.bookingRequestNo == '') {
                            $scope.bookingRequest.bookingRequestNo = data.bookingRequestHeader.bookingRequestNo;
                        }
                        $scope.getNewValues($scope.bookingRequest.bookingRequestNo);
                    }
                }).error(function(data) {
                    $('#add,#update').attr('disabled', false);
                });
            } else {
                logger.logError(logger.getErrorHtmlList(errorPropMsg));
                $timeout(function() {
                    $('.toast').attr('style', 'width: 450px !important')
                }, 1);
                isValid = true;
                $('#add,#update').attr('disabled', false);
            }

        };

        $scope.chu = function(bookingRequestForm, bookingRequest) {
            $('#add,#update').attr('disabled', true);
            $scope.bookingRequest.bookReqDt = bookingRequest.bookReqDt;
            var isValid = true;
            var warningMsg = "";
            var errorPropMsg = {};
//            var detailList = bookingHandson.getData();
//            if (utilsService.isUndefinedOrNull(detailList[0].mlo) || utilsService.isUndefinedOrNull(detailList[0].pol) || utilsService.isUndefinedOrNull(detailList[0].pod) && utilsService.isUndefinedOrNull(detailList[0].slotShortName) && utilsService.isUndefinedOrNull(detailList[0].totTues) && utilsService.isUndefinedOrNull(detailList[0].stackCode)) {
//
//                warningMsg = "<li>Please create a Booking!</li>";
//                isValid = false;
//            }
            
            var allGridData = bookingHandson.getData();
            var detailList = [];
            
            for (var i = 0; i < allGridData.length; i++) {
                var row = allGridData[i];
                
                // Check if the user actually entered ANY data in this row
                var hasMlo = row.mlo != null && String(row.mlo).trim() !== '';
                var hasPod = row.pod != null && String(row.pod).trim() !== '';
                var hasTeus = row.totTues != null && row.totTues > 0;
                var hasWeight = row.weight != null && row.weight > 0;
                
                // If the row has ANY of these, the user interacted with it.
                if (hasMlo || hasPod || hasTeus || hasWeight) {
                    row.originalRowIndex = i + 1; // Remember the actual UI row number for errors
                    detailList.push(row);
                }
            }

            if (detailList.length === 0) {
                warningMsg = "<li>Please create at least one valid Booking!</li>";
                isValid = false;
            }

            for ( var objVoyage in detailList) {
                var mlo = detailList[objVoyage].mlo;
                var pol = detailList[objVoyage].pol;
                var pod = detailList[objVoyage].pod;
                var slot = detailList[objVoyage].slotShortName;
                var subSlot = detailList[objVoyage].subslotShortName;
                var total = detailList[objVoyage].totTues;
                var stack = detailList[objVoyage].stackCode;
                var wo = detailList[objVoyage].wo;
                var oog20 = detailList[objVoyage].oog20;
                var oog40 = detailList[objVoyage].oog40;
                var oogsl = detailList[objVoyage].oogsl;
                var weight = detailList[objVoyage].weight;
                var special = detailList[objVoyage].special;
                var stack = detailList[objVoyage].stackCode;
                var shipment = detailList[objVoyage].shipment;
                var fpod = detailList[objVoyage].fpod;
                var rowNum = "Row " + (Number(objVoyage) + 1) + " :";
                var errorArr = [];
               
                
                // STRICT MANDATORY CHECKS
                if (utilsService.isUndefinedOrNull(pod) || String(pod).trim() === '') {
                    errorArr.push("Please select POD");
                    isValid = false;
                }
                if (utilsService.isUndefinedOrNull(mlo) || String(mlo).trim() === '') {
                    errorArr.push("Please select MLO");
                    isValid = false;
                }
                var podSeq, polSeq;
             // --- HIGHLIGHT: ADDED PAYER TYPE & EMAIL VARIABLES ---
                var payerType = detailList[objVoyage].payerType;
                var payerEmail = detailList[objVoyage].payerEmail;
                // -----------------------------------------------------
                if (!utilsService.isUndefinedOrNull(pod)) {
                    podSeq = pod.split('-');
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    polSeq = pol.split('-');
                }
                if (!utilsService.isUndefinedOrNull(stack)) {
                    stack = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(stack)) {
                    stack = '';
                }
                if (!utilsService.isUndefinedOrNull(shipment)) {
                    shipment = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(shipment)) {
                    shipment = '';
                }
                if (total == 0 || total == null && mlo != null) {
                    total = bookingTotalService.getBookingTotalTues(bookingHandson, Number(objVoyage));
                    bookingHandson.setDataAtRowProp(Number(objVoyage), 'totTues', total, 'loadData');
                }

                if ((mlo == 'HAP' || mlo == 'HAPAGDXB') && wo == '' && slot == 'MARSALINER' && subSlot == 'MARSALINER') {
                    errorArr.push("Please enter value in WO column, If not yet announced, enter 'TBA' for the Mlo: " + mlo);
                    // warningMsg = "<li>Please Enter Value in WO!</li>";
                    isValid = false;

                }

                // specially for mlo
                if (!utilsService.isUndefinedOrNull(pol) || !utilsService.isUndefinedOrNull(pod) || !utilsService.isUndefinedOrNull(slot) || !utilsService.isUndefinedOrNull(stack)) {
                    if (total != 0 && total != null && utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO");
                        // warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }

                }
                // for ports
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(stack)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'JAL' || polv[1] == 'JEB' || polv[1] == 'JA3') && (slot == 'MARSALINER')) {
                        errorArr.push("Please select Stack for the Mlo :" + mlo);
                        // warningMsg = "<li>Please select Stack!</li>";
                        isValid = false;
                    }

                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pol)) {
                    errorArr.push("Please select POL for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select POL</li>";
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pod)) {
                    errorArr.push("Please select POD for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select POD</li>";
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(slot)) {
                    errorArr.push("Please select SLOT for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select SLOT</li>";
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && mlo != 'NLC') {
                    if (total == 0) {
                        errorArr.push("Please fill containers value for the Mlo :" + mlo);
                        // warningMsg = "<li>Please fill value for
                        // containers!</li>";
                        isValid = false;
                    }

                }

                if (total != 0 && total != null) {
                    if (utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO ");
                        // warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }
                
                }
             // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL START ---
                if (payerType === 'Prior Loading' && (utilsService.isUndefinedOrNull(payerEmail) || String(payerEmail).trim() === '')) {
                    errorArr.push("The payer does not have an email for Prior Loading, so unable to generate proforma invoice for the Mlo: " + mlo);
                    isValid = false;
                }
                // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL END ---
                
                if (weight == 0 || weight == null) {
                    if (!utilsService.isUndefinedOrNull(mlo) && mlo != 'NLC') {
                        errorArr.push("Please Enter Value in Weight for the Mlo: " + mlo);
                        // warningMsg = "<li>Please Enter value in
                        // Weight!</li>";
                        // isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(oog20) || !utilsService.isUndefinedOrNull(oog40)) {
                    if (oog20 != 0 || oog40 != 0) {
                        if ((utilsService.isUndefinedOrNull(oogsl) || oogsl == 0) && special != "Nil Slot Loss" && special != "DAMAGED UNIT" && special!='REEFER+OOG') {
                            errorArr.push("Please fill SlotLoss Value for the Mlo: " + mlo);
                            // warningMsg = "<li>Please fill SlotLoss Value for
                            // the Mlo: "+mlo+"</li>";
                            isValid = false;
                        }
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                    if (Number(polSeq[0]) > Number(podSeq[0])) {
                        errorArr.push("POD SEQ should be greater than POL SEQ for the Mlo: " + mlo);
                        // warningMsg = "<li>POD SEQ should be greater than POL
                        // SEQ!</li>";
                        isValid = false;
                    }
                    if ((pol == pod)) {
                        errorArr.push("POL and POD values should be different for the Mlo: " + mlo);
                        // warningMsg = "<li>POL and POD values should be
                        // different!</li>";
                        isValid = false;
                    }
                    if (podSeq[1] == undefined) {
                        errorArr.push("Please select a valid pod for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pod.</li>";
                        isValid = false;
                    }
                    if (polSeq[1] == undefined) {
                        errorArr.push("Please select a valid pol for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pol.</li>";
                        isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'AEJE1' || polv[1] == 'AEJE2' || polv[1] == 'AEJE3') && shipment == 'CY/FO' && stack == '') {
                        if (!utilsService.isUndefinedOrNull(mlo)) {
                            errorArr.push("Please select the stack for the Mlo: " + mlo);
                            // warningMsg = "<li>Please select the stack for
                            // "+mlo+".</li>";
                            isValid = false;
                        }
                    }
                }
                /*
                 * if(!utilsService.isUndefinedOrNull(pod) &&
                 * !utilsService.isUndefinedOrNull(fpod)){ if(pod != fpod &&
                 * utilsService.isUndefinedOrNull(stack)){ warningMsg = "<li>Please
                 * select stack.</li>"; isValid = false; } }
                 */
                if (errorArr.length > 0) {
                    errorPropMsg[rowNum] = errorArr;
                }
            }

            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : detailList 

            };
            if (isValid) {
                if (warningMsg.length > 1) {
                    logger.logError("\n" + warningMsg);
                }
                var myURL = 'booking/request/updatebookingRequest';
                $http({
                    url : myURL,
                    data : objWholeData,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (!data.success) {
                        $('#add,#update').attr('disabled', false);
                        var errorData = '';
                        if (data.errorList != undefined) {
                            if (data.errorList.length > 0) {
                                for ( var i = 0; i < data.errorList.length; i++) {
                                    errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                                }
                            }
                        }
                        logger.logError(errorData);
                        // logger.logError("Booking Request Not Updated!");
                    } else {
                        $('#add,#update').attr('disabled', false);
                        logger.logSuccess("Updated Successfully!");
                        // $location.path("/booking/bookingrequest");
                        $scope.disableEventsPol();
                        if ($scope.bookingRequest.bookingRequestNo == '') {
                            $scope.bookingRequest.bookingRequestNo = data.bookingRequestHeader.bookingRequestNo;
                        }
                        $scope.getNewValues($scope.bookingRequest.bookingRequestNo);
                    }
                }).error(function(data) {
                    $('#add,#update').attr('disabled', false);
                });
            } else {
                $('#add,#update').attr('disabled', false);
                logger.logError(logger.getErrorHtmlList(errorPropMsg));
                $timeout(function() {
                    $('.toast').attr('style', 'width: 450px !important')
                }, 1);
                // logger.logError("\n" + warningMsg);
                isValid = true;
            }

        };

    }
    $scope.disableEventsPol = function() {
        $('#pol').multiselect('deselectAll', false);
        $('#pol').multiselect('updateButtonText');
        $('#pod').multiselect('deselectAll', false);
        $('#pod').multiselect('updateButtonText');
        $scope.polList = [];
        $scope.podList = [];
        $scope.polBasedLoad = true;
    }
    $scope.graph = function(bookingHandson, graphTeus) {
        if (bookingHandson != undefined && $scope.hansonpol != undefined) {
            var handsonData = bookingHandson.getData();
            var totalSum = [];
            for ( var i = 0; i < $scope.hansonpol.length; i++) {
                /* Sum for pol Starts */
                var polSum = 0;
                var polgroupSum = 0;
                var podSum = 0;
                var podgroupSum = 0;
                var selectedPolList = $filter('filter')(handsonData, {
                    pol : $scope.hansonpol[i]
                }, true);
                polSum = $scope.portTotalSum(selectedPolList);

                if (i != 0) {
                    var subTotalList = [];
                    for ( var k = 0; k < i; k++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pol : $scope.hansonpol[k]
                        }, true);
                        for ( var l = 0; l < selectedList.length; l++) {
                            polgroupSum += selectedList[l].totTues;
                        }
                    }
                }
                /* sum for pol ends */

                /* sum for pod starts */
                var selectedPodList = $filter('filter')(handsonData, {
                    pod : $scope.hansonpol[i]
                }, true);
                podSum = $scope.portTotalSum(selectedPodList);
                if (i != 0) {
                    var subTotalList = [];
                    for ( var n = 0; n < i; n++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pod : $scope.hansonpol[n]
                        }, true);
                        for ( var o = 0; o < selectedList.length; o++) {
                            podgroupSum += selectedList[o].totTues;
                        }
                    }
                }
                var polTotal = polSum + polgroupSum;
                var podTotal = podSum + podgroupSum;
                var total = 0;
                if (polTotal > 0) {
                    total = polTotal - podTotal;
                }
                /* sum for pod ends */
                totalSum.push(total);
            }
            if ($scope.vesselcapacity > 0) {
                var unUtilizedCapacity = $scope.vesselcapacity - 567;
                $('#container').highcharts({
                    chart : {
                        type : 'bar',
                        width : 500,
                    },
                    title : {
                        text : 'Vessel Allocation'
                    },
                    xAxis : {
                        categories : $scope.polListhands,
                        title : {
                            text : null
                        }
                    },
                    yAxis : {
                        min : 0,
                        title : {
                            text : 'Total vessel capacity consumption'
                        },
                        labels : {
                            overflow : 'justify'
                        },
                        max : unUtilizedCapacity
                    },
                    tooltip : {
                        shared : true
                    },
                    plotOptions : {
                        column : {
                            stacking : 'normal',
                            dataLabels : {
                                enabled : true,
                                color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                                style : {
                                    textShadow : '0 0 3px black'
                                }

                            }
                        },
                        series : {
                            color : 'green',
                            title : {
                                text : null
                            }
                        }
                    },
                    series : [ {
                        data : totalSum
                    } ]
                });
            }
        }

    }

    $scope.portTotalSum = function(portList) {
        var polSum = 0;
        for ( var i = 0; i < portList.length; i++) {
            polSum += portList[i].totTues;
        }
        return polSum;
    }

    $scope.getNewValues = function(bookingRequestNo) {
        $http.get('booking/request/editbookingRequest?bookingRequestId=' + bookingRequestNo).success(function(datas) {
            $scope.getEditAddValues(datas);
        }).error(function(datas) {

        });
    }
});

app.controller('bookingEditCtrl', function($scope, $rootScope, $http, $location, logger, $log, $timeout, ngDialog, $modal, $filter, utilsService, bookingService, sharedProperties, validationService, toaster, bookingTotalService) {

    var bookingHandson;
    var path = $location.path();
    var splitPath = path.split("/");
    var bookingRequestNo = splitPath[splitPath.length - 1];

    var customerarray = [];

    var copycustomerarray = {
        customer : '',
        tues : '',
        weight : ''
    };

    var slotarray = [];

    var copyslotarray = {
        slot : '',
        tues : '',
        weight : ''
    };

    // Added for chart
    $scope.data4 = [];

    // Added for SSF
    var ssfteus = 0;
    slotweightpercentage: 0, $scope.priorityList = [];
    $scope.allocationList = [];
    $scope.vesselList = [];
    $scope.serviceList = [];
    $scope.hansonslotList = [];
    $scope.hansonsubslotList = [];
    $scope.podList = [];
    // $scope.polList = [];
    // handson
    $scope.polList = [];
    $scope.hansonpayer = [];
    $scope.handsonpolvalue = [];
    $scope.podListhands = [];
    $scope.polListhands = [];
    $scope.vesselcapacity = 0;
    $scope.slotallocteus = 0;
    $scope.slotallocweight = 0;
    $scope.slotallocpercentage = 0;
    $scope.slotutilteus = 0;
    $scope.slotutilweight = 0;
    $scope.slotutilpercentage = 0;

    // Added for SSF
    $scope.ssfallocteus = 0;
    $scope.ssfallocweight = 0;
    $scope.ssfallocpercentage = 0;
    $scope.ssfutilteus = 0;
    $scope.ssfutilweight = 0;
    $scope.ssfutilpercentage = 0;

    $scope.totalallocation = 0;
    $scope.totalutilized = 0;
    $scope.mloList = [];
    $scope.validated = false;
    $scope.handson;
    $scope.robList = [];
    $scope.isRobView = false;
    $scope.bookingRequest = {
        bookReqDt : '',
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        sectorId : '',
        sectorName : '',
        moves : 0,
        vesselCapacity : '',
        slotallocteus : 0,
        slotallocweight : 0,
        slotallocpercentage : 0,
        slotutilteus : 0,
        slotutilweight : 0,
        slotutilpercentage : 0,
        totalallocation : 0,
        totalutilized : 0,
        tm20 : 0,
        tm40 : 0,
        tm45 : 0,
        td20 : 0,
        td40 : 0,
        td45 : 0,
        tr20 : 0,
        tr40 : 0,
        toog20 : 0,
        toog40 : 0,
        toogsl : 0,
        tri20 : 0,
        tri40 : 0,
        tmh40 : 0,
        tdh40 : 0,
        trh40 : 0,
        tdi20 : 0,
        tdi40 : 0,

        tdi45 : 0,

        tmi20 : 0,
        tmi40 : 0,

        todo20 : 0,
        todo40 : 0,

        toogi20 : 0,
        toogi40 : 0,

        tflexi20 : 0,
        tflexi40 : 0,
        tim51_20 : 0,
        tim51_40 : 0,
        isEdit : false
    };
    
    
    $scope.polBasedLoad = true;
    $scope.pod = [];
    $scope.slot = '';
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        onDropdownHide : function(event) {
            $timeout(function() {
                $scope.polBasedLoad = false;
            }, 2);

        }
    });

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
    });
    $(".multiselect").addClass("width_100 input-sm line-height-5");

    $scope.loadSubmitData = function() {
        $('.LoadingIndicator').show();
        if (bookingHandson != undefined) {
            bookingHandson.loadData([]);
        }
        polList();
    }; // for validation

    // for validation
    $rootScope.isEdit = false;
    $scope.validate = function(bookingRequestForm, bookingRequest) {
        $('#add,#update').attr('disabled', true);
        $scope.pol = '';
        $scope.pod = '';
        var errorObj = {};
        var errorMsg = "Same Values repeated for the columns Customer, POL, POD, FPOD, Stack, Slot, SubSlot, Invoice To, Shipment, Special,Billing Terms..";
        bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
        /*$timeout(function() {
            var errorKey = bookingTotalService.getHandsonTotalValidation(bookingHandson, $filter);
            errorObj[errorKey.join()] = errorMsg;
            if (errorKey.length == 0) {
                // if (new
                // validationService().checkFormValidity($scope.bookingRequestForm))
                // {
                if (!$rootScope.isEdit) {
                    $scope.saveBooking(bookingRequestForm, bookingRequest);
                } else {
                    $scope.update(bookingRequestForm, bookingRequest);
                }

                // } else {
                // toaster.pop('error', "Please fill the required fields",
                // logger.getErrorHtmlNew($scope.bookingRequestForm.$validationSummary),
                // 555000, 'trustedHtml');
                // }
            } else {
                logger.logError('Please correct the errors' + logger.getErrorHtml(errorObj));
                $('#add,#update').attr('disabled', false);
            }
        }, 1000);*/
        if (!$rootScope.isEdit) {
            $scope.saveBooking(bookingRequestForm, bookingRequest);
        } else {
            $scope.update(bookingRequestForm, bookingRequest);
        }
        // $('#add,#update').attr('disabled',false);
    };

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();

    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }

    var today = dd + '/' + mm + '/' + yyyy;

    $scope.bookingRequest.bookReqDt = today;
    
    $scope.getportiso = function(data) {
        $scope.portisoList = [];
        $http.post('booking/request/getportiso', data).success(function(data) {
            $scope.portisoList = data.portisoList;
        }).error(function(data) {
            logger.logError("Error loading Port ISO");
        });
    };

    $scope.$watch('bookingRequest.portiso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var dataObject = {
                bookingDate : $scope.bookingRequest.bookReqDt,
                vesselId : $scope.bookingRequest.vesselId,
                sectorId : $scope.bookingRequest.sectorId,
                voyage : $scope.bookingRequest.voyageNo,
                portiso : newValue
            };

            $scope.polList = [];
            $http.post('booking/request/getportbasedISO', dataObject).success(function(data) {
                $scope.hansonpol = [];
                angular.forEach(data.portList, function(value) {
                    $scope.hansonpol.push(value.portCode);
                });
                $scope.polListhands = angular.copy($scope.hansonpol);
                $scope.polList = angular.copy($scope.hansonpol);
                
                if ($scope.polList.length === 1) {
                    $scope.pol = [$scope.polList[0]];
                    $scope.polBasedLoad = false;
                } else {
                    $scope.pol = [];
                }

                $timeout(function() {
                    if ($scope.polList.length === 1) {
                        $('#pol').multiselect('select', $scope.polList[0]);
                    } else {
                        $('#pol').multiselect('deselectAll', false);
                    }
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                }, 2, false);
                
                if (bookingHandson != undefined) {
                    $scope.FetchPortOnEdit($scope.bookingRequest.voyageNo);
                }
            });
        }
    });

    // ADDED: Fetch Port ISO Master for Handsontable ISO Columns
    $http.get('booking/request/getportisomaster').success(function(data) {
        $scope.portIsoList = [];
        $scope.portIsoMap = {};
        $scope.portisoListMaster = data.portisoList;
        angular.forEach(data.portisoList, function(value) {
            $scope.portIsoList.push(value.id || value.port_code || value.text);
        });
        angular.forEach(data.portList, function(value) {
            $scope.portIsoMap[value.id] = value.text;
        });
        bookingTotalService.setPortIsoSourceList($scope.portIsoList);
        bookingTotalService.setPortIsoMap($scope.portIsoMap);
    }).error(function() {
        logger.logError("Error loading Port ISO Master List");
    });
    
    
    $http.get('booking/request/getPayer').success(function(datas) {
        $scope.hansonpayer = datas; 

        if (bookingHandson) {
            var columnsval = bookingTotalService.getColumnProperties(
                $scope.quotationList, $scope.mloList, $scope.hansonstackList, 
                $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, 
                $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, 
                $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent
            );
            bookingHandson.updateSettings({ columns: columnsval });
        }
    }).error(function() {
        logger.logError("Error loading  Payer List");
    });

    $scope.getDropdownvalue = function() {
        $http.get('booking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
            $scope.subSlotList = datas.subSlotList;
            $scope.hansonslot = [];
            $scope.hansonSubslot = [];
            angular.forEach($scope.slotList, function(value, key) {
                $scope.hansonslot.push(value.slotShortName);
            });
            angular.forEach($scope.subSlotList, function(value, key) {
                $scope.hansonSubslot.push(value.slotShortName);
            });
            $scope.hansonslotList = $scope.hansonslot;
            $scope.hansonsubslotList = $scope.hansonSubslot;
        }).error(function(data) {
        });

        $http.get('booking/request/mlo').success(function(datas) {
            $scope.mloList = datas;

            $http.get('booking/request/stack').success(function(datas) {

                $scope.stackList = datas;
                $scope.hansonstack = [];
                angular.forEach(datas, function(value, key) {
                    $scope.hansonstack.push(value.stackCode);
                });
                $scope.hansonstackList = $scope.hansonstack;
                handson();
                $scope.bookingRequest.voyageNo = $scope.voyageNo;
            })

        }).error(function(data) {
        });

        $http.get('booking/request/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
            ;
        });
    };

    $scope.bookResult = bookingTotalService.getBookingVessel(bookingRequestNo);
    $scope.bookResult.then(function(data) {
        $scope.bookingRequest.vesselId = data.bookingRequestHeader.vesselId;
        $scope.voyageNo = data.bookingRequestHeader.voyageNo;
        $scope.priorityList = data.listBookingRequestBean;
        console.log($scope.priorityList);
        $scope.allocationList = data.allocationList;
        // $scope.bookingRequest.bookReqDt =
        // data.bookingRequestHeader.bookReqDt;
    });
    var POL = '', POD = '';
    function polList() {
        if ($scope.pol != undefined && $scope.pol.length > 0) {
            var podList = $scope.pod.length;
            $scope.pod = podList == 0 ? [] : $scope.pod;
            POL = $scope.pol;
            POD = $scope.pod;
//            SLOT = $scope.slot;
            $scope.getEditvalues1(bookingRequestNo, $scope.pol, $scope.pod,$scope.slot);
            if (bookingHandson != undefined)
                bookingTotalService.initBookingTotalData(bookingHandson);
        }
    }
    ;

    $http.get('transbooking/request/fpod').success(function(datas) {

        $scope.fpodList = datas.fpodList;
        $scope.hansonfpod = [];
        angular.forEach(datas.fpodList, function(value, key) {
            $scope.hansonfpod.push(value.id);

        });
        $scope.hansonfpodList = $scope.hansonfpod;

    }).error(function(data) {
    });

    $scope.getDropdownvalue();

    $scope.$watch('bookingRequest.vesselId', function(newValue, oldValue) {
        $scope.bookingRequest.voyageNo = ''
        $scope.bookingRequest.sectorId = ''
        $scope.voyageList = [];
        $scope.sectorList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.bookingRequest.vesselId);

        }
    });

    // Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            $scope.robList = [];
            $scope.isRobView = false;

        });
    };

    $scope.getVoyageOnEdit = function(vesselId, voyage) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
            $scope.bookingRequest.voyageNo = voyage;
        });
    };

    $scope.$watch('bookingRequest.voyageNo', function(newValue, oldValue) {
        $scope.bookingRequest.sectorId = ''
        $scope.sectorList = [];
        if (newValue != '') {
            $scope.onChangeVoyage($scope.bookingRequest.voyageNo);
            $scope.FetchPortOnEdit($scope.bookingRequest.voyageNo);
            $scope.getRobList($scope.bookingRequest.voyageNo)
        }
    });

    $scope.getRobList = function(voyageNo) {
        var obj = {
            voyageNo : voyageNo
        };
        $http.post('booking/request/robList', obj).success(function(data) {
            // console.log(data)
            if (data.bookingRequest.length == 0) {
                $scope.isRobView = false;
            }
            $scope.robList = data.bookingRequest;
        }).error(function(data) {
        });
    }
    $scope.viewRob = function() {
        if ($scope.robList.length > 0) {
            $scope.isRobView = true;
        } else {
            $scope.isRobView = false;
        }
    }

    // getService
    $scope.onChangeVoyage = function(voyageNo) {

        $http.post('booking/request/service', voyageNo).success(function(data) {
            $scope.bookingRequest.sectorId = data.serviceList[0].id;
            $scope.getCapacity($scope.bookingRequest.vesselId, $scope.bookingRequest.sectorId);
            
            // ADDED: Load Port ISO on Voyage Change
            var dataObject = {
                bookingDate: $scope.bookingRequest.bookReqDt,
                vesselId: $scope.bookingRequest.vesselId,
                sectorId: $scope.bookingRequest.sectorId,
                voyage: $scope.bookingRequest.voyageNo
            };
            $scope.getportiso(dataObject);
        }).error(function(data) {
        });
    };

    $scope.getCapacity = function(vesselId, sectorId) {

        $http.get('booking/request/vesselcapacity?vessel=' + vesselId + '&sector=' + sectorId).success(function(datas) {
            $scope.vesselcapacity = datas;
            if ($scope.vesselcapacity > 0 && typeof bookingHandson !== 'undefined') {

                $scope.graph(bookingHandson);
            }

        }).error(function(datas) {
        });
    };
    // to be commented
    // Get Priority Loading when we change vessel and voyage
    $scope.onChangePriorityAndSlot = function(vesselId, sectorId) {

        var bookingDate = $scope.bookingRequest.bookReqDt;

        var dataObject = {
            bookingDate : bookingDate,
            vesselId : vesselId,
            sectorId : sectorId,
            voyage : $scope.bookingRequest.voyageNo
        };

        $http.post('booking/request/priorityloadingandallocation', dataObject).success(function(data) {
            $scope.priorityList = data.listBookingRequestBean;
            $scope.allocationList = data.allocationList;
        }).error(function(data) {
        });

    }

    // Get Priority Loading Edit ---on edit values get set
    $scope.onChangePriorityAndSlotEdit = function(vesselId, sectorId, bookReqDt, slotarray) {

        var bookingDate = bookReqDt;

        var dataObject = {
            bookingDate : bookReqDt,
            vesselId : vesselId,
            sectorId : sectorId,
            voyage : $scope.bookingRequest.voyageNo
        };

        $http.post('booking/request/priorityloadingandallocation', dataObject).success(function(data) {
            if (data != null) {
                $scope.priorityList = data.listBookingRequestBean;
                $scope.allocationList = data.allocationList;
            }

        }).error(function(data) {
        });

    }
    // util calculation for Edit
    $scope.fetchAllocationEdit = function(slotarray, allocationList) {
        for ( var i = 0; i < slotarray.length; i++) {
            angular.forEach($scope.allocationList, function(value, key) {
                if (value.slotCode == slotarray[i].slot) {
                    value.slotutilteus = slotarray[i].tues;
                    value.slotutilweight = slotarray[i].weight;

                    $scope.allocationList[key].slotutilteus = slotarray[i].totTues;

                    $scope.allocationList[key].slotutilweight = slotarray[i].weight;

                    var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotutilpercentage = 0;
                    }
                    // weight percentage
                    var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                    var newnumber = totalweightPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotweightpercentage = 0;
                    }
                    var graphTeus = slotarray[i].tues;
                    // $scope.graph(bookingHandson);

                }

            });

        }
    }

    // util calculation for Edit - priority
    $scope.fetchPriorityEdit = function(customerarray, priorityList) {
        for ( var i = 0; i < customerarray.length; i++) {
            angular.forEach(priorityList, function(value, key) {
                if (value.customer == customerarray[i].customer) {
                    value.priorityutilteus = customerarray[i].tues;
                    value.priorityutilweight = customerarray[i].weight;

                    var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        value.priorityutilpercentage = newnumber;
                    } else {
                        value.priorityutilpercentage = 0;
                    }

                }

            });
        }
    }

    $scope.graphEdit = function(vesselcapacity, graphTeus) {
        if (vesselcapacity > 0) {
            var unUtilizedCapacity = vesselcapacity - graphTeus;
            $('#container').highcharts({
                chart : {
                    type : 'column',
                    width : 500,
                },
                title : {
                    text : 'Vessel Allocation'
                },
                xAxis : {
                    categories : $scope.hansonpol
                },
                yAxis : {
                    min : 0,
                    title : {
                        text : 'Total vessel capacity consumption'
                    }
                },
                tooltip : {
                    shared : true
                },
                plotOptions : {
                    column : {
                        stacking : 'normal',
                        dataLabels : {
                            enabled : true,
                            color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                            style : {
                                textShadow : '0 0 3px black'
                            }

                        }
                    },
                    series : {
                        color : 'green',
                        pointWidth : 50
                    }
                },
                series : [ {
                    color : 'red',
                    name : 'Un Utilized Capacity',
                    data : [ unUtilizedCapacity ]
                }, {
                    color : 'Green',
                    name : 'Utilized Capacity',
                    data : [ graphTeus ]
                } ]
            });
        }

    }

    /*
     * $scope.$watch('pol', function(newValue, oldValue) { if (newValue != '' &&
     * bookingHandson !=undefined) {
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter);
     * bookingTotalService.filterPolPodBased
     * (bookingHandson,newValue,null,$filter); var total =
     * bookingTotalService.loadSelectedPol(bookingHandson,newValue);
     * console.log(total); } else{ $scope.pol = ''; if(bookingHandson
     * !=undefined){
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter); } } });
     */

    /*
     * $scope.$watch('pod', function(newValue, oldValue) { if (newValue != '' &&
     * bookingHandson != undefined) { var polSelec = angular.copy($scope.pol); //
     * polSelec = polSelec.split("-"); var podSelec = angular.copy(newValue);
     * podSelec = podSelec.split("-"); // if(Number(podSelec[0]) >
     * Number(polSelec[0])){
     * bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
     * bookingTotalService.filterPolPodBased(bookingHandson, '', newValue,
     * $filter); var total = bookingTotalService.loadSelectedPod(bookingHandson,
     * newValue); // }else{ // $scope.pod = ''; // if(bookingHandson !=undefined &&
     * $scope.pol !=''){ //
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter); //
     * bookingTotalService.filterPolPodBased //
     * (bookingHandson,$scope.pol,null,$filter); // }else if(bookingHandson
     * !=undefined){ //
     * bookingTotalService.loadUnFilteredList(bookingHandson,$filter); // } // } }
     * else { $scope.pod = ''; if (bookingHandson != undefined && $scope.pol !=
     * '') { bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
     * bookingTotalService.filterPolPodBased(bookingHandson, $scope.pol, null,
     * $filter); } else if (bookingHandson != undefined) {
     * bookingTotalService.loadUnFilteredList(bookingHandson, $filter); } } });
     */

//    $scope.$watch('slot', function(newValue, oldValue) {
//        if (newValue != '' && bookingHandson != undefined) {
//            bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//            bookingTotalService.filterSlotBased(bookingHandson, $scope.pod, newValue, $filter);
//        } else {
//            // $scope.pod = '';
//            if (bookingHandson != undefined && $scope.pol != '') {
//                bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//                bookingTotalService.filterSlotBased(bookingHandson, $scope.pod, newValue, $filter);
//            } else if (bookingHandson != undefined) {
//                bookingTotalService.loadUnFilteredList(bookingHandson, $filter);
//            }
//        }
//    });

    // cancel Functionality
    $scope.cancel = function() {
        $location.path("/booking/bookingrequest");
    };
    var handsonStackList = angular.copy($scope.hansonstackList);
    var stackValidator = function(value, callback) {
        setTimeout(function() {
            var stack = [];
            if (value.indexOf(',') > -1) {
                stack = value.split(',')
            } else {
                stack.push(value);
            }
            var result = bookingTotalService.checkValidStack(stack, $scope.hansonstackList)
            callback(result);
        }, 10);
    };

    $scope.speedExp = /^[0-9]{1,10}$/;
    $scope.decimalRegExp = /^[1-9]\d*(\.\d+)?$/;
    function handson() {

        $scope.FetchPortOnEdit = function(voyageNo) {

            $http.post('booking/request/pod', voyageNo).success(function(datas) {
                $scope.podList = datas;
                $scope.hansonpod = [];
                angular.forEach(datas, function(value, key) {
                    $scope.hansonpod.push(value.portCode);

                });
                $scope.podListhands = angular.copy($scope.hansonpod);
                $scope.podList = angular.copy($scope.hansonpod);
                $timeout(function() {
                    $('#pod').multiselect('deselectAll', false);
                    $('#pod').multiselect('updateButtonText');
                    $("#pod").multiselect('rebuild');
                }, 2, false);
            });

            $http.post('booking/request/port', voyageNo).success(function(datas) {
            	$scope.polList = datas;
                $scope.hansonpol = [];
                angular.forEach(datas, function(value, key) {
                    $scope.hansonpol.push(value.portCode);
                });
                $scope.polListhands = angular.copy($scope.hansonpol);
                $scope.polList = angular.copy($scope.hansonpol);
                $scope.graph(bookingHandson, $scope.polListhands);

                // 1. Assign Scope
                if ($scope.polList.length === 1) {
                    $scope.pol = [$scope.polList[0]];
                    $scope.polBasedLoad = false;
                } else {
                    $scope.pol = [];
                }

                // 2. Command the UI
                $timeout(function() {
                    if ($scope.polList.length === 1) {
                        $('#pol').multiselect('select', $scope.polList[0]);
                    } else {
                        $('#pol').multiselect('deselectAll', false);
                    }
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');
                }, 2, false);
                if (bookingHandson != undefined) {
                    var columnsval = bookingTotalService.getColumnProperties($scope.quotationList,$scope.mloList, $scope.hansonstackList, $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent);
                    bookingHandson.updateSettings({
                        columns : columnsval
                    });
                }
            }).error(function(data) {

            });
        };

        $scope.loadHandsonTable = function() {
            var myData = [];
            for ( var i = 0; i < 15; i++) {
                var json = bookingTotalService.getBookingJson();
                myData.push(json);
            }
            $scope.loadHandsonJson = angular.copy(myData);
            var handsonStackList = angular.copy($scope.hansonstackList);
            var bookingsplitteus = [];
            var container = document.getElementById('bookingRequestHandson'), save = $('save');

            bookingHandson = new Handsontable(container, {
                data : myData,
                height: 500,           
                width: '100%',
                fixedColumnsLeft : 3,
                manualColumnFreeze : true,
                rowHeights : 30,
                stretchH : 'all',
                preventOverflow: 'horizontal',
                viewportColumnRenderingOffset: 20,
                viewportRowRenderingOffset: 20,
                contextMenu : true,
                autoWrapRow : true,
                rowHeaders : true,
                beforeRemoveRow : function(index, amount) {
                    var isTrue = false;
                    console.log(bookingHandson.getData());
                    return $scope.contextDelete(index, amount);

                },
                nativeScrollbars : true,
                formulas : true,
                tabMoves : {
                    row : 0,
                    col : 1
                },
                // autoWrapRow : true,
                // colWidths : bookingTotalService.getColWidths(),
                colHeaders : bookingTotalService.getColHeaders(),
                columns : bookingTotalService.getColumnProperties($scope.quotationList,$scope.mloList, $scope.hansonstackList, $scope.polListhands, $scope.podListhands, $scope.hansonfpodList, $scope.hansonslotList, $scope.hansonsubslotList, $scope.speedExp, $scope.hansonpayer, stackValidator, $scope.decimalRegExp, $scope.isAgent),

                cells : function(row, col, prop) {
                    var cellProperties = {};
                    if (prop == 'TOTAL_TUES') {
                        cellProperties.readOnly = true;
                    } else {
                        cellProperties.readOnly = false;
                    }
                    return cellProperties;
                },

                afterChange : function(change, source) {
                    bookingTotalService.onChangeMloPayer(change, source, bookingHandson, logger);
                    bookingTotalService.syncPortIso(change, source, bookingHandson);
                    if (source === 'paste') {
                        bookingsplitteus = [];
                        var rownum = change[0][0];

                        if (change[0][1] == 'm20') {
                            $scope.bookingRequest.tm20 = getpasteTm20('m20');
                        }
                        if (change[0][1] == 'm40') {
                            $scope.bookingRequest.tm40 = getpasteTm20('m40');
                        }

                        if (change[0][1] == 'm45') {
                            $scope.bookingRequest.tm45 = getpasteTm20('m45');
                        }

                        if (change[0][1] == 'd20') {
                            $scope.bookingRequest.td20 = getpasteTm20('d20');
                        }

                        if (change[0][1] == 'd40') {
                            $scope.bookingRequest.td40 = getpasteTm20('d40');
                        }

                        if (change[0][1] == 'd45') {
                            $scope.bookingRequest.td45 = getpasteTm20('d45');
                        }

                        if (change[0][1] == 'r20') {
                            $scope.bookingRequest.tr20 = getpasteTm20('r20');
                        }

                        if (change[0][1] == 'r40') {
                            $scope.bookingRequest.tr40 = getpasteTm20('r40');
                        }
                        if (change[0][1] == 'oog20') {
                            $scope.bookingRequest.toog20 = getpasteTm20('oog20');
                        }
                        if (change[0][1] == 'oog40') {
                            $scope.bookingRequest.toog40 = getpasteTm20('oog40');
                        }
                        if (change[0][1] == 'ri20') {
                            $scope.bookingRequest.tri20 = getpasteTm20('ri20');
                        }
                        if (change[0][1] == 'ri40') {
                            $scope.bookingRequest.tri40 = getpasteTm20('ri40');
                        }
                        if (change[0][1] == 'mh40') {
                            $scope.bookingRequest.tmh40 = getpasteTm20('mh40');
                        }
                        if (change[0][1] == 'dh40') {
                            $scope.bookingRequest.tdh40 = getpasteTm20('dh40');
                        }
                        if (change[0][1] == 'rh40') {
                            $scope.bookingRequest.trh40 = getpasteTm20('rh40');
                        }
                        if (change[0][1] == 'di20') {
                            $scope.bookingRequest.tdi20 = getpasteTm20('di20');
                        }
                        if (change[0][1] == 'di40') {
                            $scope.bookingRequest.tdi40 = getpasteTm20('di40');
                        }

                        if (change[0][1] == 'di45') {
                            $scope.bookingRequest.tdi45 = getpasteTm20('di45');
                        }

                        if (change[0][1] == 'mi20') {
                            $scope.bookingRequest.tmi20 = getpasteTm20('mi20');
                        }
                        if (change[0][1] == 'mi40') {
                            $scope.bookingRequest.tmi40 = getpasteTm20('mi40');
                        }

                        if (change[0][1] == 'odo20') {
                            $scope.bookingRequest.todo20 = getpasteTm20('odo20');
                        }
                        if (change[0][1] == 'odo40') {
                            $scope.bookingRequest.todo40 = getpasteTm20('odo40');
                        }

                        if (change[0][1] == 'oogi20') {
                            $scope.bookingRequest.toogi20 = getpasteTm20('oogi20');
                        }
                        if (change[0][1] == 'oogi40') {
                            $scope.bookingRequest.toogi40 = getpasteTm20('oogi40');
                        }

                        if (change[0][1] == 'flexi20') {
                            $scope.bookingRequest.tflexi20 = getpasteTm20('flexi20');
                        }
                        if (change[0][1] == 'flexi40') {
                            $scope.bookingRequest.tflexi40 = getpasteTm20('flexi40');
                        }
                        if (change[0][1] == 'im51_20') {
                            $scope.bookingRequest.tim51_20 = getpasteTm20('im51_20');
                        }
                        if (change[0][1] == 'im51_40') {
                            $scope.bookingRequest.tim51_40 = getpasteTm20('im51_40');
                        }

                        var rlen = bookingHandson.countRows();
                        var m20 = isNaN(this.getDataAtCell(rlen - 1, 7)) ? 0 : this.getDataAtCell(rlen - 1, 7);
                        if (m20 == null) {
                            this.setDataAtCell(rlen - 1, 7, 0, 'edit');
                        } else {
                            this.setDataAtCell(rlen - 1, 7, m20, 'edit');
                        }

                        var pasteTotal = 0, pasteCont = 0, pastetotal20 = 0, pastetotal40 = 0, pastetotempty = 0, pastetotladen = 0, pastetoogsl = 0;
                        for ( var row = 0; row <= rlen; row++) {
                            var m20 = isNaN(this.getDataAtRowProp(row, 'm20')) ? 0 : this.getDataAtRowProp(row, 'm20');
                            console.log("m20" + m20);

                            var m40 = isNaN(this.getDataAtRowProp(row, 'm40')) ? 0 : this.getDataAtRowProp(row, 'm40');
                            var tm40 = 2 * (isNaN(this.getDataAtRowProp(row, 'm40')) ? 0 : this.getDataAtRowProp(row, 'm40'));
                            var m45 = isNaN(this.getDataAtRowProp(row, 'm45')) ? 0 : this.getDataAtRowProp(row, 'm45');
                            var tm45 = 2 * (isNaN(this.getDataAtRowProp(row, 'm45')) ? 0 : this.getDataAtRowProp(row, 'm45'));
                            var d20 = isNaN(this.getDataAtRowProp(row, 'd20')) ? 0 : this.getDataAtRowProp(row, 'd20');
                            var d40 = isNaN(this.getDataAtRowProp(row, 'd40')) ? 0 : this.getDataAtRowProp(row, 'd40');
                            var td40 = 2 * (isNaN(this.getDataAtRowProp(row, 'd40')) ? 0 : this.getDataAtRowProp(row, 'd40'));
                            var d45 = isNaN(this.getDataAtRowProp(row, 'd45')) ? 0 : this.getDataAtRowProp(row, 'd45');
                            var td45 = 2 * (isNaN(this.getDataAtRowProp(row, 'd45')) ? 0 : this.getDataAtRowProp(row, 'd45'))
                            var r20 = isNaN(this.getDataAtRowProp(row, 'r20')) ? 0 : this.getDataAtRowProp(row, 'r20');
                            var r40 = isNaN(this.getDataAtRowProp(row, 'r40')) ? 0 : this.getDataAtRowProp(row, 'r40');
                            var tr40 = 2 * (isNaN(this.getDataAtRowProp(row, 'r40')) ? 0 : this.getDataAtRowProp(row, 'r40'));
                            var oog20 = isNaN(this.getDataAtRowProp(row, 'oog20')) ? 0 : this.getDataAtRowProp(row, 'oog20');
                            var oog40 = isNaN(this.getDataAtRowProp(row, 'oog40')) ? 0 : this.getDataAtRowProp(row, 'oog40');
                            var toog40 = 2 * (isNaN(this.getDataAtRowProp(row, 'oog40')) ? 0 : this.getDataAtRowProp(row, 'oog40'));
                            var ri20 = isNaN(this.getDataAtRowProp(row, 'ri20')) ? 0 : this.getDataAtRowProp(row, 'ri20');
                            var ri40 = isNaN(this.getDataAtRowProp(row, 'ri40')) ? 0 : this.getDataAtRowProp(row, 'ri40');
                            var tri40 = 2 * (isNaN(this.getDataAtRowProp(row, 'ri40')) ? 0 : this.getDataAtRowProp(row, 'ri40'));

                            var im5_20 = isNaN(this.getDataAtRowProp(row, 'im51_20')) ? 0 : this.getDataAtRowProp(row, 'im51_20');
                            var im5_40 = isNaN(this.getDataAtRowProp(row, 'im51_40')) ? 0 : this.getDataAtRowProp(row, 'im51_40');
                            var tim5_40 = 2 * (isNaN(this.getDataAtRowProp(row, 'im51_40')) ? 0 : this.getDataAtRowProp(row, 'im51_40'));
                            var flexi_20 = isNaN(this.getDataAtRowProp(row, 'flexi20')) ? 0 : this.getDataAtRowProp(row, 'flexi20');
                            var flexi_40 = isNaN(this.getDataAtRowProp(row, 'flexi40')) ? 0 : this.getDataAtRowProp(row, 'flexi40');
                            var tflexi_40 = 2 * (isNaN(this.getDataAtRowProp(row, 'flexi40')) ? 0 : this.getDataAtRowProp(row, 'flexi40'));
                            var oogsl = 1 * (isNaN(this.getDataAtRowProp(row, 'oogsl')) ? 0 : this.getDataAtRowProp(row, 'oogsl'));
                            var Total = m20 + tm40 + tm45 + d20 + td40 + td45 + r20 + tr40 + oog20 + toog40 + ri20 + tri40 + oogsl + tim5_40 + tflexi_40 + im5_20 + flexi_20;
                            var totCont = m20 + m40 + m45 + d20 + r20 + oog20 + ri20 + ri40 + oogsl;
                            var total20 = m20 + d20 + r20 + oog20 + ri20;
                            var total40 = m40 + m45 + d40 + d45 + r40 + oog40 + ri40;
                            var totempty = m20 + m40 + m45;
                            var totladen = m20 + m40 + m45 + d20 + d40 + d45 + r20 + r40 + oog20 + oog40 + oogsl;
                            var totoogsl = oogsl;
                            this.setDataAtRowProp(rownum, 'totTues', Total, '');

                            pasteTotal += Total;
                            pasteCont += totCont;
                            pastetotal20 += total20;
                            pastetotal40 += total40;
                            pastetotempty += totempty;
                            pastetotladen += totladen;
                            pastetoogsl += totoogsl;

                            $scope.totals = pasteTotal;
                            $scope.twenty = pastetotal20;
                            $scope.fourty = pastetotal40;
                            $scope.laden = pastetotladen;
                            $scope.mdcont = pastetotempty;
                            $scope.totcont = pasteCont;

                            $scope.toogsl = pastetoogsl;

                            $scope.bookingRequest.tm20 = getpasteTm20('m20');
                            $scope.bookingRequest.tm40 = getpasteTm20('m40');
                            $scope.bookingRequest.tm45 = getpasteTm20('m45');
                            $scope.bookingRequest.td20 = getpasteTm20('d20');
                            $scope.bookingRequest.td40 = getpasteTm20('d40');
                            $scope.bookingRequest.td45 = getpasteTm20('d45');
                            $scope.bookingRequest.tr20 = getpasteTm20('r20');
                            $scope.bookingRequest.tr40 = getpasteTm20('r40');
                            $scope.bookingRequest.toogsl = getpasteTm20('oogsl');

                        }

                    }
                    function getpasteTm20(m20) {
                        var sum = 0;
                        angular.forEach(myData, function(dat, key) {
                            sum = sum + dat[m20];
                        });
                        return sum;
                    }
                    if (source === 'loadData') {
                        return;
                    } else {
                        var rownum = change[0][0];

                        if (change[0][1] == 'm20') {
                            $scope.bookingRequest.tm20 = getTm20(bookingHandson.getData(), 'm20');
                        }

                        if (change[0][1] == 'm40') {
                            $scope.bookingRequest.tm40 = getTm20(bookingHandson.getData(), 'm40');
                        }

                        if (change[0][1] == 'm45') {
                            $scope.bookingRequest.tm45 = getTm20(bookingHandson.getData(), 'm45');
                        }

                        if (change[0][1] == 'd20') {
                            $scope.bookingRequest.td20 = getTm20(bookingHandson.getData(), 'd20');
                        }

                        if (change[0][1] == 'd40') {
//                            $scope.bookingRequest.td40 = getTm20(bookingHandson.getData(), 'd40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                            var tDi40 = D40 + D45;
                            if (DH40 > tDi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'dh40', 0, 'loadData');
                                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.td40 = getTm20(bookingHandson.getData(), 'd40');
                            }

                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                            var tD4045 = D40 + D45;
                            if (DI40 > tD4045) {
                                bookingHandson.setDataAtRowProp(rownum, 'di40', 0);
                                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdi40 = getTm20('di40');
                            }
                        }

                        if (change[0][1] == 'd45') {
                            $scope.bookingRequest.td45 = getTm20(bookingHandson.getData(), 'd45');
                        }

                        if (change[0][1] == 'r20') {
                            $scope.bookingRequest.tr20 = getTm20(bookingHandson.getData(), 'r20');
                        }

                        if (change[0][1] == 'r40') {
                            $scope.bookingRequest.tr40 = getTm20(bookingHandson.getData(), 'r40');
                        }
                        if (change[0][1] == 'oog20') {
                            $scope.bookingRequest.toog20 = getTm20(bookingHandson.getData(), 'oog20');
                        }
                        if (change[0][1] == 'oog40') {
                            $scope.bookingRequest.toog40 = getTm20(bookingHandson.getData(), 'oog40');
                        }

                        if (change[0][1] == 'oogsl') {
                            $scope.bookingRequest.toogsl = getTm20(bookingHandson.getData(), 'oogsl');

                            console.log(" $scope.bookingRequest.toogsl" + $scope.bookingRequest.toogsl)

                        }
                        if (change[0][1] == 'ri20') {
                            $scope.bookingRequest.tri20 = getTm20(bookingHandson.getData(), 'ri20');
                        }
                        if (change[0][1] == 'ri40') {
                            $scope.bookingRequest.tri40 = getTm20(bookingHandson.getData(), 'ri40');
                        }
                        if (change[0][1] == 'flexi20') {
                            $scope.bookingRequest.tflexi20 = getTm20(bookingHandson.getData(), 'flexi20');
                        }
                        if (change[0][1] == 'flexi40') {
                            $scope.bookingRequest.tflexi40 = getTm20(bookingHandson.getData(), 'flexi40');
                        }
                        if (change[0][1] == 'im51_20') {
                            $scope.bookingRequest.tim51_20 = getTm20(bookingHandson.getData(), 'im51_20');
                        }
                        if (change[0][1] == 'im51_40') {
                            $scope.bookingRequest.tim51_40 = getTm20(bookingHandson.getData(), 'im51_40');
                        }

                        if (change[0][1] == 'mh40') {

                            var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                            var M45 = bookingHandson.getDataAtRowProp(rownum, 'm45');
                            var MH40 = bookingHandson.getDataAtRowProp(rownum, 'mh40');
                            ;
                            var tmi40 = M40 + M45;
                            if (MH40 > tmi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'mh40', 0, 'loadData');
                                logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                            } else {
                                $scope.bookingRequest.tmh40 = getTm20(bookingHandson.getData(), 'mh40');
                            }
                        }
                        if (change[0][1] == 'dh40') {

                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                            var tDi40 = D40 + D45;
                            if (DH40 > tDi40) {
                                bookingHandson.setDataAtRowProp(rownum, 'dh40', 0, 'loadData');
                                logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdh40 = getTm20(bookingHandson.getData(), 'dh40');
                            }
                        }
                        if (change[0][1] == 'rh40') {

                            var RH40 = bookingHandson.getDataAtRowProp(rownum, 'rh40');
                            var R4O = bookingHandson.getDataAtRowProp(rownum, 'r40');
                            ;
                            if (RH40 > R4O) {
                                bookingHandson.setDataAtRowProp(rownum, 'rh40', 0, 'loadData');
                                logger.logError("RH40 value should be less than or equal to R4O!");
                            } else {
                                $scope.bookingRequest.trh40 = getTm20(bookingHandson.getData(), 'rh40');
                            }
                        }
                        if (change[0][1] == 'di20') {

                            var DI20 = bookingHandson.getDataAtRowProp(rownum, 'di20');
                            var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                            if (DI20 > D20) {
                                bookingHandson.setDataAtRowProp(rownum, 'di20', 0, 'loadData');
                                logger.logError("DI20 value should be less than or equal to D20!");
                            } else {
                                $scope.bookingRequest.tdi20 = getTm20(bookingHandson.getData(), 'di20');
                            }
                        }

                        if (change[0][1] == 'di40') {

                            var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var tD4045 = D40 + D45;
                            if (DI40 > tD4045) {
                                bookingHandson.setDataAtRowProp(rownum, 'di40', 0, 'loadData');
                                logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                            } else {
                                $scope.bookingRequest.tdi40 = getTm20(bookingHandson.getData(), 'di40');
                            }
                        }

                        /* Validation added */

                        if (change[0][1] == 'di45') {

                            var DI45 = bookingHandson.getDataAtRowProp(rownum, 'di45');
                            var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                            var tD45 = D45;
                            if (DI45 > tD45) {
                                bookingHandson.setDataAtRowProp(rownum, 'di45', 0, 'loadData');
                                logger.logError("DI45 value should be less than or equal to D45!!!");
                            } else {
                                $scope.bookingRequest.tDI45 = getTm20('di45');
                            }
                        }

                        if (change[0][1] == 'odo20') {

                            var ODO20 = bookingHandson.getDataAtRowProp(rownum, 'odo20');
                            var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                            if (ODO20 > D20) {
                                bookingHandson.setDataAtRowProp(rownum, 'odo20', 0, 'loadData');
                                logger.logError("ODO20 value should be less than or equal to D20!");
                            } else {
                                $scope.bookingRequest.todo20 = getTm20('odo20');
                            }
                        }

                        if (change[0][1] == 'odo40') {

                            var ODO40 = bookingHandson.getDataAtRowProp(rownum, 'odo40');
                            var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                            if (ODO40 > D40) {
                                bookingHandson.setDataAtRowProp(rownum, 'odo40', 0, 'loadData');
                                logger.logError("ODO40 value should be less than or equal to D40!");
                            } else {
                                $scope.bookingRequest.todo40 = getTm20('odo40');
                            }
                        }

                        if (change[0][1] == 'oogi20') {

                            var OOGI20 = bookingHandson.getDataAtRowProp(rownum, 'oogi20');
                            var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                            if (OOGI20 > OOG20) {
                                bookingHandson.setDataAtRowProp(rownum, 'oogi20', 0, 'loadData');
                                logger.logError("OOGI20 value should be less than or equal to OOG20!");
                            } else {
                                $scope.bookingRequest.toogi20 = getTm20('oogi20');
                            }
                        }

                        if (change[0][1] == 'oogi40') {

                            var OOGI40 = bookingHandson.getDataAtRowProp(rownum, 'oogi40');
                            var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                            if (OOGI40 > OOG40) {
                                bookingHandson.setDataAtRowProp(rownum, 'oogi40', 0, 'loadData');
                                logger.logError("OOGI40 value should be less than or equal to OOG40!");
                            } else {
                                $scope.bookingRequest.toogi40 = getTm20('oogi40');
                            }
                        }

                        if (change[0][1] == 'mi20') {

                            var MI20 = bookingHandson.getDataAtRowProp(rownum, 'mi20');
                            var M20 = bookingHandson.getDataAtRowProp(rownum, 'm20');
                            if (MI20 > M20) {
                                bookingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'loadData');
                                logger.logError("MI20 value should be less than or equal to M20!");
                            } else {
                                $scope.bookingRequest.tmi20 = getTm20(bookingHandson.getData(), 'mi20');
                            }
                        }

                        if (change[0][1] == 'mi40') {

                            var MI40 = bookingHandson.getDataAtRowProp(rownum, 'mi40');
                            var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                            if (MI40 > M40) {
                                bookingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'loadData');
                                logger.logError("MI40 value should be less than or equal to M40!");
                            } else {
                                $scope.bookingRequest.tmi40 = getTm20(bookingHandson.getData(), 'mi40');
                            }
                        }

//                        if (change[0][1] == 'pod') {
//
//                            var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
//                            var podValue = pod.split('-');
//
//                            bookingHandson.setDataAtRowProp(rownum, 'fpod', podValue[1], 'edit');
//                        }

                        if (change[0][1] == 'weight') {
                            $scope.fetchOnChangeSlot(copyslotarray, bookingsplitteus);

                        }

                        if (change[0][1] == 'slotShortName') {
                            var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', slot, 'loadData');

                        }

                        if (change[0][1] == 'mlo') {
                            bookingHandson.setDataAtRowProp(rownum, 'invoiceToShort', '', 'loadData');
                            
                            var tempSlot= bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                            var tempSubSlot= bookingHandson.getDataAtRowProp(rownum, 'subslotShortName');
                            if(utilsService.isUndefinedOrNull(tempSlot) || utilsService.isUndefinedOrNull(tempSubSlot)){
                                bookingHandson.setDataAtRowProp(rownum, 'slotShortName', 'MARSALINER', 'loadData');
                                bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', 'MARSALINER', 'loadData');    
                            }
                            
                            //bookingHandson.setDataAtRowProp(rownum, 'slotShortName', 'SSF', 'loadData');
                            //bookingHandson.setDataAtRowProp(rownum, 'subslotShortName', 'SSF', 'loadData');
                            var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                            var teus = bookingHandson.getDataAtRowProp(rownum, 'totTues');
                            var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                            copycustomerarray.customer = ml;
                            copycustomerarray.weight = wt;
                            copycustomerarray.tues = teus;
                            customerarray.push(copycustomerarray);
                            // change mlo will affect priority , in edit page
                            $scope.fetchOnChangePriority(customerarray);

                        }
                        var oogsl = bookingHandson.getDataAtRowProp(rownum, 'oogsl');
                        var OOG20 = bookingHandson.getDataAtRowProp(rownum, 'oog20');
                        var OOG40 = bookingHandson.getDataAtRowProp(rownum, 'oog40');
                        var special = bookingHandson.getDataAtRowProp(rownum, 'special');
                        if(special!='HALF HEIGHT'  &&  special!='OVERWEIGHT UNITS' &&  special!='DAMAGED UNIT' && special!='REEFER+OOG'){
                        if ((OOG20 == null || OOG20 == 0) && (OOG40 == null || OOG40 == 0)) {
                            if (change[0][1] == 'oogsl') {

                                if (oogsl != 0) {

                                    bookingHandson.setDataAtRowProp(rownum, 'oogsl', 0, 'loadData');
                                    logger.logError("Please enter values for OOG20 and OOG40");
                                    return false;
                                }
                            }
                        }
                        }
                        if (change[0][1] == 'pol' || change[0][1] == 'pod') {
                            var voyageId = sharedProperties.getObject();
                            var seqofpod, seqofpol;
                            var pol = bookingHandson.getDataAtRowProp(rownum, 'pol');
                            var pod = bookingHandson.getDataAtRowProp(rownum, 'pod');
                            seqofpol = pol.split('-');
                            if (!utilsService.isUndefinedOrNull(pod)) {
                                seqofpod = pod.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pod)) {
                                seqofpol = pol.split('-');
                            }
                            if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                                if (Number(seqofpol[0]) > Number(seqofpod[0])) {
                                    logger.logError("POD SEQ should be greater than POL SEQ!");
                                }
                                if ((pol == pod)) {
                                    logger.logError("POL and POD values should be different!");
                                }
                                if (seqofpol[1] == undefined) {
                                    logger.logError("Please select a valid pol.");
                                }
                                if (seqofpod[1] == undefined) {
                                    logger.logError("Please select a valid pod.");
                                }
                            }

                            if (pol != "" && pod != "" && pol != undefined && pod != undefined) {
                                var url = 'booking/request/fetchvesselcapacity?pol=' + pol + '&pod=' + pod + '&voyageId=' + voyageId;

                            }
                        }

                        var rlen = bookingHandson.countRows();
                        var a = 0, total = 0, weight = 0, w = 0, toogsl = 0;
                        var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
                        for ( var i = 0; i < rlen; i++) {
                            a = 0;
                            w = 0;
                            bookingTotalService.getBookingTotalTues(bookingHandson, i);
                            if (rownum == i) {
                                a = bookingTotalService.getBookingTotalTues(bookingHandson, i);
                                bookingHandson.setDataAtRowProp(i, 'totTues', a, 'loadData');
                            }

                            var fulltotal = bookingTotalService.getFullTotal(bookingHandson, i);
                            // console.log(i+"totTues"+fulltotal);
                            w = bookingTotalService.getRowWeight(bookingHandson, i);
                            tw = bookingTotalService.getRowTotal20Weight(bookingHandson, i);
                            fw = bookingTotalService.getRowTotal40Weight(bookingHandson, i);
                            ld = bookingTotalService.getLoadingWeight(bookingHandson, i);
                            md = bookingTotalService.getEmptyContainers(bookingHandson, i);
                            cont = bookingTotalService.getContainer(bookingHandson, i);

                            total += fulltotal;
                            weight += w;
                            twenty += tw;
                            fourty += fw;
                            laden += ld;
                            mdcont += md;
                            totcont += cont;
                            $scope.totals = total;
                            $scope.toogsl = toogsl;
                            console.log("$scope.toogsl" + $scope.toogsl)
                            $scope.totalutilized = $scope.totals;
                            $scope.weight = weight;
                            $scope.twenty = twenty;
                            $scope.fourty = fourty;
                            $scope.laden = laden;
                            $scope.mdcont = mdcont;
                            $scope.totcont = totcont;
                            $scope.$digest();
                            // total tues split and set to ita respective slot
                            if (bookingsplitteus.length == 0 && bookingHandson.getDataAtRowProp(i, 'slotShortName') != null) {

                                var jsonbookspl = {
                                    slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                                    total : fulltotal,
                                    weight : w
                                }
                                bookingsplitteus.push(jsonbookspl);

                            } else if (bookingsplitteus.length > 0 && bookingHandson.getDataAtRowProp(i, 'slotShortName') != '' && bookingHandson.getDataAtRowProp(i, 'slotShortName') != null) {

                                var obj = [];
                                obj = $filter('filter')(bookingsplitteus, {
                                    slot : bookingHandson.getDataAtRowProp(i, 'slotShortName')
                                });

                                if (obj != undefined && obj.length > 0) {

                                    var totalspli = fulltotal;
                                    var weightspli = w;

                                    var jsonbookspl = {
                                        slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                                        total : totalspli,
                                        weight : weightspli
                                    }

                                    var removearr = [];
                                    removearr = bookingsplitteus.filter(function(el) {
                                        return el.slot !== bookingHandson.getDataAtRowProp(i, 'slotShortName');
                                    });

                                    removearr.push(jsonbookspl);
                                    bookingsplitteus = removearr;
                                } else {
                                    var jsonbookspl = {
                                        slot : bookingHandson.getDataAtRowProp(i, 'slotShortName'),
                                        total : fulltotal,
                                        weight : w
                                    }
                                    bookingsplitteus.push(jsonbookspl);
                                }
                            }
                        }
                    }

                    function getTm20(myData, m20) {
                        var sum = 0;
                        angular.forEach(myData, function(dat, key) {
                            sum = sum + dat[m20];
                        });
                        return sum;
                    }

                    var slot = bookingHandson.getDataAtRowProp(rownum, 'slotShortName');
                    var teus = $scope.totalutilized;
                    var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                    copyslotarray.slot = slot;
                    copyslotarray.weight = wt;
                    copyslotarray.tues = teus;

                    if (slotarray.slot == slot) {

                    } else {
                        slotarray.push(slotarray);
                    }

                    var ml = bookingHandson.getDataAtRowProp(rownum, 'mlo');
                    var teus = $scope.totalutilized;
                    var wt = bookingHandson.getDataAtRowProp(rownum, 'weight');
                    copycustomerarray.customer = ml;
                    copycustomerarray.weight = wt;
                    copycustomerarray.tues = teus;
                    customerarray.push(copycustomerarray);
                    $scope.fetchOnChangeSlot(copyslotarray, bookingsplitteus);
                    $scope.fetchOnChangePriority(customerarray);

                },
                afterRender : function() {
                    $scope.graph(bookingHandson);

                }
            });
        }

        ///////////context menu delete call////////////////
        $scope.contextDelete = function(index,amount){
            var isDefault = false;
            var dataVal = angular.copy(bookingHandson.getData());
            ngDialog.openConfirm().then(function() {
                if (dataVal[index].bookingDetailId != "" && dataVal[index].bookingDetailId != undefined) {
            if (dataVal[index].approvedBy != 'Y') {
                var bookingDetailId = dataVal[index].bookingDetailId;
                var BookingRequestResultBean = {
                    "bookingDetailId" : bookingDetailId,
                    "bookingReqId" : $scope.bookingReqId
                }
                var url = 'booking/request/checkTranshipmentBookingExsists?bookingReqDtlId=' + bookingDetailId;
                $http.post(url).success(function(data) {
                    if (data == true) {
                        var message = "Next level Transhipment Booking is available, can't delete this Booking Request";
                        $scope.openNgConform(message);
                    } else {
                        var deleteurl = 'booking/request/deleteBookingRequest';
                        $http.post(deleteurl, BookingRequestResultBean).success(function(result) {
                            console.log(result);
                            if (result) {
                                bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                                dataVal.splice(index, amount);
                                bookingHandson.loadData(dataVal);
                                isDefault = true;
                                if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                    $scope.bookingRequest.bookingRequestNo = '';
                                }
                                logger.logSuccess("Booking Request Deleted successfully");
                                // For Hit the onchange while
                                // deleted row
                                $scope.reloadGrid();
                            } else {
                                logger.logError("Booking Request Not Deleted");
                            }
                        });
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                var message = "Next level Transhipment Booking Or Loading is available, can't delete this Booking Request";
                $scope.openNgConform(message);
                bookingHandson.loadData(dataVal);
            }
                } else {
                    bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                    dataVal.splice(index, amount);
                    bookingHandson.loadData(dataVal);
                    if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                        $scope.bookingRequest.bookingRequestNo = '';
                    }
                }
            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
                bookingHandson.loadData(dataVal);
            });
            return isDefault
        }
///////////context menu delete call end////////////////
        
        $scope.alertMessage = function(index, amount) {
            var dataVal = angular.copy(bookingHandson.getData());
            var isDefault = false;
            // For Single Delete
            debugger;
            if (amount === 1) {
                ngDialog.openConfirm().then(function() {
                    if (dataVal != undefined) {
                        debugger;
                        for(var c=dataVal.length-1;c>=0;c--){
                            (function(c) {
                            if(dataVal[c].defaultcheckBoxId==true){
                                index=c;    
                        if (dataVal[c].bookingDetailId != "" && dataVal[c].bookingDetailId != undefined) {
                            if (dataVal[c].approvedBy != 'Y') {
                                var bookingDetailId = dataVal[c].bookingDetailId;
                                var BookingRequestResultBean = {
                                    "bookingDetailId" : bookingDetailId,
                                    "bookingReqId" : $scope.bookingRequest.bookingRequestNo
                                }
                                var url = 'booking/request/checkTranshipmentBookingExsists?bookingReqDtlId=' + bookingDetailId;
                                $http.get(url).success(function(data) {
                                    if (data == true) {
                                        var message = "Next level Transhipment Booking is available, can't delete this Booking Request";
                                        $scope.openNgConform(message);
                                    } else {
                                        var deleteurl = 'booking/request/deleteBookingRequest';
                                        $http.post(deleteurl, BookingRequestResultBean).success(function(result) {
                                            console.log(result);
                                            if (result) {
                                                bookingTotalService.clearDeleteRecords(bookingHandson, c, amount);
                                                dataVal.splice(c, amount);
                                                bookingHandson.loadData(dataVal);
                                                if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                                    $scope.bookingRequest.bookingRequestNo = '';
                                                }
                                                logger.logSuccess("Booking Request Deleted successfully");
                                                // For Hit the onchange while
                                                // deleted row
                                                $scope.reloadGrid();
                                            } else {
                                                logger.logError("Booking Request Not Deleted");
                                            }
                                        });
                                    }
                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                            } else {
                                var message = "Next level Transhipment Booking Or Loading is available, can't delete this Booking Request";
                                $scope.openNgConform(message);
                            }
                        } else {
                            bookingTotalService.clearDeleteRecords(bookingHandson, c, amount);
                            dataVal.splice(c, amount);
                            bookingHandson.loadData(dataVal);
                            if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                $scope.bookingRequest.bookingRequestNo = '';
                            }
                        }

                    }
                        })(c);  
                }}

                }, function(reason) {
                    console.log('Modal promise rejected. Reason: ', reason);
                    bookingHandson.loadData(dataVal);
                });
            }
            // For Multi Delete
            else {
                var deleteList = bookingTotalService.deleteBookingRequest(bookingHandson, index, amount);
                if (deleteList.length > 0) {
                    var objWholeData = {
                        'bookingRequestHeader' : $scope.bookingRequest,
                        'bookingRequest' : deleteList
                    };
                    ngDialog.openConfirm().then(function() {
                        if (dataVal != undefined) {
                            var deleteurl = 'booking/request/deleteAllBookingRequest';
                            $http.post(deleteurl, objWholeData).success(function(result) {
                                console.log(result);
                                if (result.success) {
                                    if (result.bookingRequest.length === 0) {
                                        bookingTotalService.clearDeleteRecords(bookingHandson, index, amount);
                                        dataVal.splice(index, amount);
                                        bookingHandson.loadData(dataVal);
                                        if (!bookingTotalService.checkBookingAvailable(bookingHandson, $filter)) {
                                            $scope.bookingRequest.bookingRequestNo = '';
                                        }
                                    } else {
                                        for ( var h = 0; h < result.bookingRequest.length; h++) {
                                            var obj = result.bookingRequest[h];
                                            var selectedItem = $filter('filter')(dataVal, {
                                                mlo : obj.mlo
                                            }, true)[0];
                                            var index = dataVal.indexOf(selectedItem);
                                            if (index != -1) {
                                                bookingTotalService.clearDeleteRecords(bookingHandson, index, 1);
                                                dataVal.splice(index, 1);
                                            }
                                        }
                                        if (result.transMloList.length > 0) {
                                            var message = "Next level Transhipment Booking is available, can't delete these Booking Request(s)";
                                            message += result.transMloList;
                                            $scope.openNgConform(message);
                                        }
                                        bookingHandson.loadData(dataVal);
                                    }
                                    logger.logSuccess("Booking Request Deleted successfully");
                                    $scope.reloadGrid();
                                } else {
                                    logger.logError("Booking Request Not Deleted");
                                    bookingHandson.loadData(dataVal);
                                }
                            });
                        }

                    }, function(reason) {
                        console.log('Modal promise rejected. Reason: ', reason);
                        bookingHandson.loadData(dataVal);
                    });
                } else {
                    var message = "Please Select the Booking which is not loaded.";
                    $scope.openNgConform(message);
                    bookingHandson.loadData(dataVal);
                }
            }
            return isDefault;
        }

        $scope.reloadGrid = function() {
            var rlen = bookingHandson.countRows();
            var m20 = isNaN(bookingHandson.getDataAtCell(rlen - 1, 7)) ? 0 : bookingHandson.getDataAtCell(rlen - 1, 7);
            if (m20 == null) {
                bookingHandson.setDataAtCell(rlen - 1, 7, 0, 'edit');
            } else {
                bookingHandson.setDataAtCell(rlen - 1, 7, m20, 'edit');
            }
        }

        $scope.openNgConform = function(message) {
            $scope.view = message;
            ngDialog.openConfirm({
                template : 'quotation',
                scope : $scope
            }).then(function(value) {
            });
        }

        $scope.fetchOnChangePriority = function(customerarray) {

            for ( var i = 0; i < customerarray.length; i++) {
                angular.forEach($scope.priorityList, function(value, key) {
                    if (value.customer == customerarray[i].customer) {
                        value.priorityutilteus = customerarray[i].tues;
                        value.priorityutilweight = customerarray[i].weight;

                        var totalPercentage = (value.priorityutilteus / value.priorityallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.priorityutilpercentage = newnumber;
                        } else {
                            value.priorityutilpercentage = 0;
                        }

                    }

                });
            }

        }

        $scope.getpayer = function(ml) {
            var url = 'booking/request/fetchpayerCode?ml=' + ml;
            $http.post(url).success(function(data) {
                $scope.payerlist = data;

                angular.forEach(data, function(value, key) {
                    if (value.mloshort == ml) {
                        $scope.hansonpayer.push(value.invoiceToShort);
                    }
                })

            });

        }

        $scope.fetchOnChangeSlot = function(slotarray, bookingsplitteus) {
            var totalUtil = 0;
            for ( var i = 0; i < bookingsplitteus.length; i++) {
                angular.forEach($scope.allocationList, function(value, key) {
                    if (value.slotName == bookingsplitteus[i].slot) {

                        $scope.allocationList[key].slotutilteus = bookingsplitteus[i].total;
                        value.slotutilteus = bookingsplitteus[i].total;
                        $scope.allocationList[key].slotutilweight = bookingsplitteus[i].weight;

                        totalUtil += value.slotutilteus;
                        var totalPercentage = (value.slotutilteus / value.slotallocteus) * 100;
                        var newnumber = totalPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            value.slotutilpercentage = newnumber + '%';
                        } else {
                            value.slotutilpercentage = 0;
                        }

                        // weight percentage
                        var totalweightPercentage = (value.slotutilweight / value.slotallocweight) * 100;
                        var newnumber = totalweightPercentage.toFixed(parseInt(2));
                        if (newnumber != 0 && newnumber != 'NaN') {
                            $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                        } else {
                            $scope.allocationList[key].slotweightpercentage = 0;
                        }

                    }

                });
            }
            if ($scope.totals > 0) {
                $scope.totalutilized = $scope.totals;

            } else {
                $scope.totalutilized = 0;
            }

        }

        $("#addRow").click(function(e) {
            var gtdata = bookingHandson.getData();
            bookingHandson.alter('insert_row', parseInt(gtdata.length), 1);
            bookingHandson.render();
        });

        $("#deleteRow").click(function() {
            var $container = $("#bookingRequestHandson");
            var data = bookingHandson.getData();
            var count=0;
            var tmpDelete ='';
            var startIndex = 0;
            if (data.length > 1) {
                var obj = $filter('filter')(data, {
                    defaultcheckBoxId : true
                },true);
                
                if(obj!=undefined && obj.length>0){
                    return $scope.alertMessage(obj.length, 1);
                }
                
//                for(var c=data.length-1;c>=0;c--){
//                    if(data[c].defaultcheckBoxId==true){
////                        if(count == 0){
////                            startIndex = c;
////                        }
//                        bookingHandson.alter('remove_row',c );
//                        count++;
//                       
////                        if(tmpDelete==''){
////                            tmpDelete=c;
////                        }else{
////                            tmpDelete=tmpDelete+','+c;
////                        }
//                    }
//                }
//                bookingHandson.alter('remove_row',tmpDelete );
            }
           
           // bookingHandson.alter('remove_row',startIndex,2 );
            if(count<1){
                logger.logError("Please select the rows to be deleted");
            }
        });
        function getediTm20(datas, m20) {
            var sum = 0;
            angular.forEach(datas.bookingRequest, function(dat, key) {
                sum = sum + dat[m20];
            });
            return sum;
        }
        $scope.getEditvalues1 = function(bookingRequestNo, pol, pod,slot) {
            $scope.bookingRequest.isEdit = true;
            $http.get('booking/request/editbookingRequestPol?bookingRequestId=' + bookingRequestNo + "&pol=" + pol + "&pod=" + pod+"&slot="+slot).success(function(datas) {
                if (datas.bookingRequestHeader.vesselId != null) {
                    $('.LoadingIndicator').hide();
                    $scope.isAgent = datas.agent;
                    $scope.bookingRequest.bookReqDt = datas.bookingRequestHeader.bookReqDt;
                    $scope.bookingRequest.bookingRequestNo = datas.bookingRequestHeader.bookingRequestNo;
                    $scope.bookingRequest.vesselId = datas.bookingRequestHeader.vesselId;
                    $scope.bookingRequest.moves = datas.bookingRequestHeader.moves;
                    $scope.getVoyageOnEdit($scope.bookingRequest.vesselId, datas.bookingRequestHeader.voyageNo);
                    $scope.bookingRequest.voyageNo = datas.bookingRequestHeader.voyageNo;
                    $scope.bookingRequest.sectorId = datas.bookingRequestHeader.sectorId;
                    $scope.vesselcapacity = datas.bookingRequestHeader.vesselCapacity;
                    $scope.totalallocation = datas.bookingRequestHeader.vesselCapacity;
                    $scope.onChangePriorityAndSlotEdit($scope.bookingRequest.vesselId, $scope.bookingRequest.sectorId, $scope.bookingRequest.bookReqDt, datas.bookingRequest);
                    $scope.slotheader = datas.portsSplitList.slotSet;
                    $scope.slotReportList = datas.portsSplitList.resultList;
                    $scope.bookingRequest.isEdit = datas.bookingRequestHeader.isEdit;
                    $scope.initailweight = datas.weight;

                    /*
                     * for (var k = 0; k < datas.bookingRequest.length; k++) {
                     * var mlo = datas.bookingRequest[k].mlo;
                     * $scope.getpayer(mlo); }
                     */

                    for ( var k = 0; k < datas.bookingRequest.length; k++) {
                        copyslotarray.slot = datas.bookingRequest[k].slot;
                        copyslotarray.weight = datas.bookingRequest[k].weight;
                        copyslotarray.tues = datas.bookingRequest[k].totTues;
                        slotarray.push(copyslotarray);
                    }

                    for ( var k = 0; k < datas.bookingRequest.length; k++) {
                        copycustomerarray.customer = datas.bookingRequest[k].mlo;
                        copycustomerarray.weight = datas.bookingRequest[k].weight;
                        copycustomerarray.tues = datas.bookingRequest[k].totTues;
                        customerarray.push(copycustomerarray);
                    }
                    $scope.loadHandsonTable();
                    bookingHandson.loadData(datas.bookingRequest);
                    var rlen = bookingHandson.countRows();
                    var a = 0, total = 0, weight = 0, w = 0, oogsl = 0, toogsl = 0;
                    var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
                    for ( var i = 0; i < rlen; i++) {
                        a = bookingTotalService.getBookingTotalTues(bookingHandson, i);
                        bookingHandson.setDataAtRowProp(i, 'totTues', a, 'loadData');
                        var fulltotal = bookingTotalService.getFullTotal(bookingHandson, i);
                        w = bookingTotalService.getRowWeight(bookingHandson, i);
                        tw = bookingTotalService.getRowTotal20Weight(bookingHandson, i);
                        fw = bookingTotalService.getRowTotal40Weight(bookingHandson, i);
                        ld = bookingTotalService.getLoadingWeight(bookingHandson, i);
                        md = bookingTotalService.getEmptyContainers(bookingHandson, i);
                        cont = bookingTotalService.getContainer(bookingHandson, i);

                        total += a;
                        toogsl += oogsl
                        weight += w;
                        twenty += tw;
                        fourty += fw;
                        laden += ld;
                        mdcont += md;
                        totcont += cont;
                        $scope.totals = total;
                        $scope.toogsl = toogsl;
                        $scope.totalutilized = $scope.totals;
                        $scope.weight = weight;
                        $scope.twenty = twenty;
                        $scope.fourty = fourty;
                        $scope.laden = laden;
                        $scope.mdcont = mdcont;
                        $scope.totcont = totcont;
                        $scope.bookingRequest.tm20 = getediTm20(datas, 'm20');
                        $scope.bookingRequest.tm40 = getediTm20(datas, 'm40');
                        $scope.bookingRequest.tm45 = getediTm20(datas, 'm45');
                        $scope.bookingRequest.tr20 = getediTm20(datas, 'r20');
                        $scope.bookingRequest.tr40 = getediTm20(datas, 'r40');
                        $scope.bookingRequest.td20 = getediTm20(datas, 'd20');
                        $scope.bookingRequest.td40 = getediTm20(datas, 'd40');
                        $scope.bookingRequest.td45 = getediTm20(datas, 'd45');
                        $scope.bookingRequest.toog20 = getediTm20(datas, 'oog20');
                        $scope.bookingRequest.toog40 = getediTm20(datas, 'oog40');
                        $scope.bookingRequest.toogsl = getediTm20(datas, 'oogsl');
                        $scope.bookingRequest.tri20 = getediTm20(datas, 'ri20');
                        $scope.bookingRequest.tri40 = getediTm20(datas, 'ri40');
                        $scope.bookingRequest.tmh40 = getediTm20(datas, 'mh40');
                        $scope.bookingRequest.tdh40 = getediTm20(datas, 'dh40');
                        $scope.bookingRequest.trh40 = getediTm20(datas, 'rh40');
                        $scope.bookingRequest.tdi20 = getediTm20(datas, 'di20');
                        $scope.bookingRequest.tdi40 = getediTm20(datas, 'di40');

                        $scope.bookingRequest.tdi45 = getediTm20(datas, 'di45');

                        $scope.bookingRequest.tmi20 = getediTm20(datas, 'mi20');
                        $scope.bookingRequest.tmi40 = getediTm20(datas, 'mi40');

                        $scope.bookingRequest.todo20 = getediTm20(datas, 'odo20');
                        $scope.bookingRequest.todo40 = getediTm20(datas, 'odo40');

                        $scope.bookingRequest.toogi20 = getediTm20(datas, 'oogi20');
                        $scope.bookingRequest.toogi40 = getediTm20(datas, 'oogi40');

                        $scope.bookingRequest.tflexi20 = getediTm20(datas, 'flexi20');
                        $scope.bookingRequest.tflexi40 = getediTm20(datas, 'flexi40');
                        $scope.bookingRequest.tim51_20 = getediTm20(datas, 'im51_20');
                        $scope.bookingRequest.tim51_40 = getediTm20(datas, 'im51_40');

                        bookingHandson.updateSettings({
                            cells : function(row, col, prop) {
                                var cellProperties = {};
                                var rowObj = bookingHandson.getData()[row];
                                if (typeof rowObj != "undefined") {
                                    var rowObj = bookingHandson.getData()[row];
                                    if (typeof rowObj != "undefined") {
                                        if (bookingHandson.getData()[row]['approvedBy'] === 'Y' && col != 0) {
                                            cellProperties.readOnly = true;
                                        }
                            			if (bookingHandson.getData()[row]['proformaReciptNo'] != null && bookingHandson.getData()[row]['proformaReciptNo'] != undefined && bookingHandson.getData()[row]['proformaReciptNo'] != 'N' && col != 0) {
                                			//cellProperties.readOnly = true;
                            			}
                                    }
                                }
                                return cellProperties;
                            }
                        })

                    }
                    
                    var gtdata = bookingHandson.getData();
                    for ( var i = 0; i < 15; i++) {
                        if($scope.pol.length == 1){
                            var pol=$scope.pol[0];
                            var json = bookingTotalService.getBookingJsonForOnePol(pol);
                        }else{
                            var json = bookingTotalService.getBookingJson();
                        }
                        if (gtdata != null && gtdata != undefined) {
                            gtdata.push(json);
                        } else {
                            gtdata = [];
                            gtdata.push(json);
                        }
                    }
                    $scope.onloadList = gtdata;
                    bookingHandson.loadData($scope.onloadList);
                    bookingTotalService.initBookingTotalData(bookingHandson);
                    bookingTotalService.getMloInit(bookingHandson);
                    
                    /*var gtdata = bookingHandson.getData();
                    bookingHandson.alter('insert_row', parseInt(gtdata.length), 15);
                    bookingTotalService.initBookingTotalData(bookingHandson);
                    bookingTotalService.getMloInit(bookingHandson);*/
                } else {
                    $('.LoadingIndicator').hide();
                    $scope.loadHandsonTable();

                }
            }).error(function(datas) {
            });

        }

        $scope.saveBooking = function(bookingRequestForm, bookingRequest) {
            $('#add,#update').attr('disabled', true);
            $scope.bookingRequest.bookReqDt = bookingRequest.bookReqDt;
            var isValid = true;
            var warningMsg = "";
            var errorPropMsg = {};
//            var detailList = bookingHandson.getData();
//            if (utilsService.isUndefinedOrNull(detailList[0].mlo) || utilsService.isUndefinedOrNull(detailList[0].pol) || utilsService.isUndefinedOrNull(detailList[0].pod) && utilsService.isUndefinedOrNull(detailList[0].slotShortName) && utilsService.isUndefinedOrNull(detailList[0].totTues) && utilsService.isUndefinedOrNull(detailList[0].stackCode)) {
//
//                warningMsg = "<li>Please create a Booking!</li>";
//                isValid = false;
//            }

            var allGridData = bookingHandson.getData();
            var detailList = [];
            
            for (var i = 0; i < allGridData.length; i++) {
                var row = allGridData[i];
                
                // Check if the user actually entered ANY data in this row
                var hasMlo = row.mlo != null && String(row.mlo).trim() !== '';
                var hasPod = row.pod != null && String(row.pod).trim() !== '';
                var hasTeus = row.totTues != null && row.totTues > 0;
                var hasWeight = row.weight != null && row.weight > 0;
                
                // If the row has ANY of these, the user interacted with it.
                if (hasMlo || hasPod || hasTeus || hasWeight) {
                    row.originalRowIndex = i + 1; // Remember the actual UI row number for errors
                    detailList.push(row);
                }
            }

            if (detailList.length === 0) {
                warningMsg = "<li>Please create at least one valid Booking!</li>";
                isValid = false;
            }
            
            for ( var objVoyage in detailList) {
                var mlo = detailList[objVoyage].mlo;
                var pol = detailList[objVoyage].pol;
                var pod = detailList[objVoyage].pod;
                var slot = detailList[objVoyage].slotShortName;
                var subSlot = detailList[objVoyage].subslotShortName;
                var total = detailList[objVoyage].totTues;
                var stack = detailList[objVoyage].stackCode;
                var wo = detailList[objVoyage].wo;
                var oog20 = detailList[objVoyage].oog20;
                var oog40 = detailList[objVoyage].oog40;
                var oogsl = detailList[objVoyage].oogsl;
                var weight = detailList[objVoyage].weight;
                var stack = detailList[objVoyage].stackCode;
                var shipment = detailList[objVoyage].shipment;
                var fpod = detailList[objVoyage].fpod;
                var rowNum = "Row " + detailList[objVoyage].originalRowIndex + " :";
                var errorArr = [];
                
                // STRICT MANDATORY CHECKS
                if (utilsService.isUndefinedOrNull(pod) || String(pod).trim() === '') {
                    errorArr.push("Please select POD");
                    isValid = false;
                }
                if (utilsService.isUndefinedOrNull(mlo) || String(mlo).trim() === '') {
                    errorArr.push("Please select MLO");
                    isValid = false;
                }
//                var rowNum = "Row " + (Number(objVoyage) + 1) + " :";
//                var errorArr = [];
                var podSeq, polSeq;
             // --- HIGHLIGHT: ADDED PAYER TYPE & EMAIL VARIABLES ---
                var payerType = detailList[objVoyage].payerType;
                var payerEmail = detailList[objVoyage].payerEmail;
                // -----------------------------------------------------
                if (!utilsService.isUndefinedOrNull(pod)) {
                    podSeq = pod.split('-');
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    polSeq = pol.split('-');
                }
                if (!utilsService.isUndefinedOrNull(stack)) {
                    stack = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(stack)) {
                    stack = '';
                }
                if (!utilsService.isUndefinedOrNull(shipment)) {
                    shipment = stack.toUpperCase();
                } else if (utilsService.isUndefinedOrNull(shipment)) {
                    shipment = '';
                }
                if (total == 0 || total == null && mlo != null) {
                    total = bookingTotalService.getBookingTotalTues(bookingHandson, Number(objVoyage));
                    bookingHandson.setDataAtRowProp(Number(objVoyage), 'totTues', total, 'loadData');
                }

                if ((mlo == 'HAP' || mlo == 'HAPAGDXB') && wo == '' && slot == 'MARSALINER' && subSlot == 'MARSALINER') {
                    errorArr.push("Please enter value in WO column, If not yet announced, enter 'TBA' for the Mlo: " + mlo);
                    // warningMsg = "<li>Please Enter Value in WO!</li>";
                    isValid = false;

                }

                // specially for mlo
                if (!utilsService.isUndefinedOrNull(pol) || !utilsService.isUndefinedOrNull(pod) || !utilsService.isUndefinedOrNull(slot) || !utilsService.isUndefinedOrNull(stack)) {
                    if (total != 0 && total != null && utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO");
                        // warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }

                }
                // for ports
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(stack)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'JAL' || polv[1] == 'JEB' || polv[1] == 'JA3') && (slot == 'MARSALINER')) {
                        errorArr.push("Please select Stack for the Mlo :" + mlo);
                        // warningMsg = "<li>Please select Stack!</li>";
                        isValid = false;
                    }

                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pol)) {
                    errorArr.push("Please select POL for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select POL</li>";
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(pod)) {
                    errorArr.push("Please select POD for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select POD</li>";
                    isValid = false;
                }
                if (!utilsService.isUndefinedOrNull(mlo) && utilsService.isUndefinedOrNull(slot)) {
                    errorArr.push("Please select SLOT for the Mlo :" + mlo);
                    // warningMsg = "<li>Please select SLOT</li>";
                    isValid = false;
                }

                if (!utilsService.isUndefinedOrNull(mlo) && mlo != 'NLC') {
                    if (total == 0) {
                        errorArr.push("Please fill containers value for the Mlo :" + mlo);
                        // warningMsg = "<li>Please fill value for
                        // containers!</li>";
                        isValid = false;
                    }
                }

                if (total != 0 && total != null) {
                    if (utilsService.isUndefinedOrNull(mlo)) {
                        errorArr.push("Please select MLO ");
                        // warningMsg = "<li>Please select MLO!</li>";
                        isValid = false;
                    }
                }
                
             // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL START ---
                if (payerType === 'Prior Loading' && (utilsService.isUndefinedOrNull(payerEmail) || String(payerEmail).trim() === '')) {
                    errorArr.push("The payer does not have an email for Prior Loading, so unable to generate proforma invoice for the Mlo: " + mlo);
                    isValid = false;
                }
                // --- HIGHLIGHT: ADDED SAVE/UPDATE VALIDATION FOR PRIOR LOADING EMAIL END ---
                
                if (weight == 0 || weight == null) {
                    if (!utilsService.isUndefinedOrNull(mlo) && mlo != 'NLC') {
                        errorArr.push("Please Enter Value in Weight for the Mlo: " + mlo);
                        // warningMsg = "<li>Please Enter value in
                        // Weight!</li>";
                        // isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(oog20) || !utilsService.isUndefinedOrNull(oog40)) {
                    if (oog20 != 0 || oog40 != 0) {
                        if ((utilsService.isUndefinedOrNull(oogsl) || oogsl == 0) && special != "Nil Slot Loss" && special != "DAMAGED UNIT" && special!='REEFER+OOG') {
                            errorArr.push("Please fill SlotLoss Value for the Mlo: " + mlo);
                            // warningMsg = "<li>Please fill SlotLoss Value for
                            // the Mlo: "+mlo+"</li>";
                            isValid = false;
                        }
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol) && !utilsService.isUndefinedOrNull(pod)) {
                    if (Number(polSeq[0]) > Number(podSeq[0])) {
                        errorArr.push("POD SEQ should be greater than POL SEQ for the Mlo: " + mlo);
                        // warningMsg = "<li>POD SEQ should be greater than POL
                        // SEQ!</li>";
                        isValid = false;
                    }
                    if ((pol == pod)) {
                        errorArr.push("POL and POD values should be different for the Mlo: " + mlo);
                        // warningMsg = "<li>POL and POD values should be
                        // different!</li>";
                        isValid = false;
                    }
                    if (podSeq[1] == undefined) {
                        errorArr.push("Please select a valid pod for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pod.</li>";
                        isValid = false;
                    }
                    if (polSeq[1] == undefined) {
                        errorArr.push("Please select a valid pol for the Mlo: " + mlo);
                        // warningMsg = "<li>Please select a valid pol.</li>";
                        isValid = false;
                    }
                }
                if (!utilsService.isUndefinedOrNull(pol)) {
                    var polv = pol.split('-');
                    if ((polv[1] == 'AEJE1' || polv[1] == 'AEJE2' || polv[1] == 'AEJE3') && shipment == 'CY/FO' && stack == '') {
                        if (!utilsService.isUndefinedOrNull(mlo)) {
                            errorArr.push("Please select the stack for the Mlo: " + mlo);
                            // warningMsg = "<li>Please select the stack for
                            // "+mlo+".</li>";
                            isValid = false;
                        }
                    }
                }
                /*
                 * if(!utilsService.isUndefinedOrNull(pod) &&
                 * !utilsService.isUndefinedOrNull(fpod)){ if(pod != fpod &&
                 * utilsService.isUndefinedOrNull(stack)){ warningMsg = "<li>Please
                 * select stack.</li>"; isValid = false; } }
                 */
                if (errorArr.length > 0) {
                    errorPropMsg[rowNum] = errorArr;
                }
            }

            var objWholeData = {
                'bookingRequestHeader' : $scope.bookingRequest,
                'bookingRequest' : detailList 

            };

            if (isValid) {
                if (warningMsg.length > 1) {
                    logger.logError("\n" + warningMsg);
                }
                var myURL = 'booking/request/updatebookingRequest';
                $http({
                    url : myURL,
                    data : objWholeData,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (!data.success) {
                        $('#add,#update').attr('disabled', false);
                        var errorData = '';
                        if (data.errorList != undefined) {
                            if (data.errorList.length > 0) {
                                for ( var i = 0; i < data.errorList.length; i++) {
                                    errorData = errorData + '<span>' + data.errorList[i] + '</span><br>';
                                }
                            }
                        }
                        logger.logError(errorData);
                    } else {
                        $('#add,#update').attr('disabled', false);
                        logger.logSuccess("Updated Successfully!");

                        if ($scope.bookingRequest.bookingRequestNo == '') {
                            $scope.bookingRequest.bookingRequestNo = data.bookingRequestHeader.bookingRequestNo;
                        }
                        //$scope.loadHandsonTable();
                        $scope.getEditvalues1($scope.bookingRequest.bookingRequestNo, POL, POD,$scope.slot);
                    }
                }).error(function(data) {
                    $('#add,#update').attr('disabled', false);
                });
            } else {
                logger.logError(logger.getErrorHtmlList(errorPropMsg));
                $timeout(function() {
                    $('.toast').attr('style', 'width: 450px !important')
                }, 1);
                isValid = true;
                $('#add,#update').attr('disabled', false);
            }

        };
    }
    $scope.graph = function(bookingHandson) {
        if (bookingHandson != undefined && $scope.hansonpol != undefined) {
            var handsonData = bookingHandson.getData();
            var totalSum = [];
            for ( var i = 0; i < $scope.hansonpol.length; i++) {
                /* Sum for pol Starts */
                var polSum = 0;
                var polgroupSum = 0;
                var podSum = 0;
                var podgroupSum = 0;
                var selectedPolList = $filter('filter')(handsonData, {
                    pol : $scope.hansonpol[i]
                }, true);
                polSum = $scope.portTotalSum(selectedPolList);

                if (i != 0) {
                    var subTotalList = [];
                    for ( var k = 0; k < i; k++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pol : $scope.hansonpol[k]
                        }, true);
                        for ( var l = 0; l < selectedList.length; l++) {
                            polgroupSum += selectedList[l].totTues;
                        }
                    }
                }
                /* sum for pol ends */

                /* sum for pod starts */
                var selectedPodList = $filter('filter')(handsonData, {
                    pod : $scope.hansonpol[i]
                }, true);
                podSum = $scope.portTotalSum(selectedPodList);
                if (i != 0) {
                    var subTotalList = [];
                    for ( var n = 0; n < i; n++) {
                        var selectedList = $filter('filter')(handsonData, {
                            pod : $scope.hansonpol[n]
                        }, true);
                        for ( var o = 0; o < selectedList.length; o++) {
                            podgroupSum += selectedList[o].totTues;
                        }
                    }
                }
                var polTotal = polSum + polgroupSum;
                var podTotal = podSum + podgroupSum;
                var total = 0;
                if (polTotal > 0) {
                    total = polTotal - podTotal;
                }
                /* sum for pod ends */
                totalSum.push(total);
            }
            // console.log(totalSum);
            if ($scope.vesselcapacity > 0) {
                var unUtilizedCapacity = $scope.vesselcapacity - 567;
                $('#container').highcharts({
                    chart : {
                        type : 'bar',
                        width : 500,
                    },
                    title : {
                        text : 'Vessel Allocation'
                    },
                    xAxis : {
                        categories : $scope.polListhands,
                        title : {
                            text : null
                        }
                    },
                    yAxis : {
                        min : 0,
                        title : {
                            text : 'Total vessel capacity consumption'
                        },
                        labels : {
                            overflow : 'justify'
                        },
                        max : unUtilizedCapacity
                    },
                    tooltip : {
                        shared : true
                    },
                    plotOptions : {
                        column : {
                            stacking : 'normal',
                            dataLabels : {
                                enabled : true,
                                color : (Highcharts.theme && Highcharts.theme.dataLabelsColor) || 'white',
                                style : {
                                    textShadow : '0 0 3px black'
                                }

                            }
                        },
                        series : {
                            color : 'green',
                            title : {
                                text : null
                            }
                        }
                    },
                    series : [ {
                        data : totalSum
                    } ]
                });
            }
        }

    }

    $scope.portTotalSum = function(portList) {
        var polSum = 0;
        for ( var i = 0; i < portList.length; i++) {
            polSum += portList[i].totTues;
        }
        return polSum;
    }

});

app.controller('bookingViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, $state, utilsService, bookingService, sharedProperties,$stateParams ) {

    $scope.bookingRequest = {
        bookReqDt : '',
        vesselId : '',
        vesselName : '',
        sectorId : '',
        sectorName : ''
    }
    $scope.bookingRequestDetail = [];
    
    $scope.actionFlag = $stateParams.flag; 
    $scope.viewTotals = { teu: 0, weight: 0 };

//    var path = $location.path();
//    var splitPath = path.split("/");
//    var bookingRequestNo = splitPath[splitPath.length - 1];
    
    var bookingRequestNo = $stateParams.bookingReqId;
    $scope.actionFlag = $stateParams.flag;
    var currentMloCode = $stateParams.mloCode;
//    $http.get('booking/request/editbookingRequest?bookingRequestId=' + bookingRequestNo).success(function(datas) {
//
//        $scope.bookingRequest.bookReqDt = datas.bookingRequestHeader.bookReqDt;
//        $scope.bookingRequest.vesselId = datas.bookingRequestHeader.vesselName;
//        $scope.bookingRequest.voyageNo = datas.bookingRequestHeader.voyageNo;
//        $scope.bookingRequest.sectorId = datas.bookingRequestHeader.sectorId;
//        $scope.bookingRequestDetail = datas.bookingRequest;
//
//    });
    
    $scope.init = function() {
//        var url = 'booking/request/editbookingRequest';
//        var params = { bookingRequestId: bookingRequestNo };
    	
    	var url = '';
        var params = {};

        if ($scope.actionFlag === 'H') {
        //	var bookingRequestNo = $stateParams.bookingReqId;
            url = 'btl/Reports/getSpecificBookingDetails'; 
            params = { 
                bookReqId: bookingRequestNo, 
                pol: $stateParams.pol, 
                pod: $stateParams.pod 
            };
        }
        
        else if (currentMloCode) {
            url = 'booking/request/getCustomerSpecificBooking'; 
            params = { 
                bookingRequestId: bookingRequestNo,
                mloCode: currentMloCode 
            };
        }
        
        else {
            url = 'booking/request/editbookingRequest';
            params = { bookingRequestId: bookingRequestNo };
        }

        $http.get(url, { params: params }).success(function(datas) {
            $scope.bookingRequest.bookReqDt = datas.bookingRequestHeader.bookReqDt;
            $scope.bookingRequest.vesselId = datas.bookingRequestHeader.vesselName;
            $scope.bookingRequest.voyageNo = datas.bookingRequestHeader.voyageNo;
            $scope.bookingRequest.sectorId = datas.bookingRequestHeader.sectorId;
            $scope.bookingRequestDetail = datas.bookingRequest;

            if ($scope.actionFlag === 'H') {
                $scope.calculateTotals();
            }
        });
    };
    
    
 // Total Calculation Logic
    $scope.calculateTotals = function() {
        $scope.viewTotals.teu = 0;
        $scope.viewTotals.weight = 0;
        angular.forEach($scope.bookingRequestDetail, function(row) {
            $scope.viewTotals.teu += Number(row.totTues || 0);
            $scope.viewTotals.weight += Number(row.weight || 0);
        });
    };

    $scope.cancelView = function() {
        $state.go('app.salesmarketing.bookingrequest.list');
    };
    
//    $scope.cancelView = function() {
//        if ($scope.actionFlag === 'H') {
//            window.close(); 
//        } else {
//            $state.go('app.salesmarketing.bookingrequest.list');
//        }
//    };

    $scope.init();
});

app.factory('bookingService', function($http) {
    var objectValue = {};
    return {
        getObject : function() {
            return objectValue;
        },

        setObject : function(value) {
            objectValue = value;
        }
    }
});

app.service("bookingTotalService", function($http, $q, $timeout, ngDialog) {
    var totalBookingData = [];
    var portIsoSourceList = [];
    var portIsoMap = {};

    function getPortCode(portValue) {
        if (!portValue) {
            return '';
        }
        var text = String(portValue);
        return text.indexOf('-') > -1 ? text.substring(text.indexOf('-') + 1) : text;
    }

    this.setPortIsoSourceList = function(list) {
        portIsoSourceList = list || [];
    };

    this.setPortIsoMap = function(map) {
        portIsoMap = map || {};
    };

    this.syncPortIso = function(change, source, bookingHandson) {
        if (!change || source === 'loadData' || source === 'syncPortIso') {
            return;
        }
        angular.forEach(change, function(changeRow) {
            var row = changeRow[0];
            var prop = changeRow[1];
            var newValue = changeRow[3];
            if (prop == 'pol') {
                bookingHandson.setDataAtRowProp(row, 'poliso', portIsoMap[getPortCode(newValue)] || '', 'syncPortIso');
            } else if (prop == 'pod') {
                bookingHandson.setDataAtRowProp(row, 'podiso', portIsoMap[getPortCode(newValue)] || '', 'syncPortIso');
                var fpodVal = getPortCode(newValue);
                bookingHandson.setDataAtRowProp(row, 'fpod', fpodVal, 'syncPortIso');
                bookingHandson.setDataAtRowProp(row, 'fpodiso', portIsoMap[fpodVal] || '', 'syncPortIso');
            } else if (prop == 'fpod') {
                bookingHandson.setDataAtRowProp(row, 'fpodiso', portIsoMap[getPortCode(newValue)] || '', 'syncPortIso');
            }
        });
    };
    this.getBookingTotalTues = function(bookingHandson, i) {
        var a = (this.getRowTotal20Weight(bookingHandson, i)) + 2 * (this.getRowTotal40Weight(bookingHandson, i));
        return a;
    };

    this.getFullTotal = function(bookingHandson, i) {
        var fulltotal = (this.getRowTotal20Weight(bookingHandson, i) + 2 * (this.getRowTotal40Weight(bookingHandson, i)));
        return fulltotal;
    }

    this.getRowWeight = function(bookingHandson, i) {
        var weigh = (bookingHandson.getDataAtRowProp(i, 'weight') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'weight');
        var weight = 1 * (isNaN(parseFloat(weigh)) ? 0 : parseFloat(weigh));
        return weight;
    }

    this.getRowTotal20Weight = function(bookingHandson, i) {
        var M20 = (bookingHandson.getDataAtRowProp(i, 'm20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm20');
        var D20 = (bookingHandson.getDataAtRowProp(i, 'd20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd20');
        var R20 = (bookingHandson.getDataAtRowProp(i, 'r20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'r20');
        var OOG20 = (bookingHandson.getDataAtRowProp(i, 'oog20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oog20');
        var RI20 = (bookingHandson.getDataAtRowProp(i, 'ri20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'ri20');
        var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl');
        var flexi_20 = (bookingHandson.getDataAtRowProp(i, 'flexi20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'flexi20');
        var im51_20 = (bookingHandson.getDataAtRowProp(i, 'im51_20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'im51_20');
        var totalRowWeight = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20) + 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)) + 1 * (isNaN(parseInt(flexi_20)) ? 0 : parseInt(flexi_20)) + 1 * (isNaN(parseInt(im51_20)) ? 0 : parseInt(im51_20)));

        return totalRowWeight;
    }

    this.getRowTotal40Weight = function(bookingHandson, i) {
        var M40 = (bookingHandson.getDataAtRowProp(i, 'm40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm40');
        var M45 = (bookingHandson.getDataAtRowProp(i, 'm45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm45');
        var D40 = (bookingHandson.getDataAtRowProp(i, 'd40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd40');
        var D45 = (bookingHandson.getDataAtRowProp(i, 'd45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'd45');
        var R40 = (bookingHandson.getDataAtRowProp(i, 'r40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'r40');
        var OOG40 = (bookingHandson.getDataAtRowProp(i, 'oog40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oog40');
        var RI40 = (bookingHandson.getDataAtRowProp(i, 'ri40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'ri40');
        var flexi_40 = (bookingHandson.getDataAtRowProp(i, 'flexi40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'flexi40');
        var im51_40 = (bookingHandson.getDataAtRowProp(i, 'im51_40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'im51_40');
        var total40 = (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40) + 1 * (isNaN(parseInt(flexi_40)) ? 0 : parseInt(flexi_40)) + 1 * (isNaN(parseInt(im51_40)) ? 0 : parseInt(im51_40)));

        return total40;
    }

    this.getLoadingWeight = function(bookingHandson, i) {
        var totalLoadingWeight = (this.getRowTotal20Weight(bookingHandson, i)) + 2 * (this.getRowTotal40Weight(bookingHandson, i));
        return totalLoadingWeight;
    }

    this.getEmptyContainers = function(bookingHandson, i) {
        var M20 = (bookingHandson.getDataAtRowProp(i, 'm20') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm20');
        var M40 = (bookingHandson.getDataAtRowProp(i, 'm40') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm40');
        var M45 = (bookingHandson.getDataAtRowProp(i, 'm45') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'm45');
        var emptyContainerTotal = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45));
        return emptyContainerTotal;
    }

    this.getContainer = function(bookingHandson, i) {
        var oogsl = (bookingHandson.getDataAtRowProp(i, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(i, 'oogsl');
        var containerTotal = (this.getRowTotal20Weight(bookingHandson, i)) + (this.getRowTotal40Weight(bookingHandson, i));
        containerTotal += 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl));

        return containerTotal;
    }
    this.getColumnProperties = function(quotationList,mloList, hansonstackList, polListhands, podListhands, hansonfpodList, hansonslotList, hansonsubslotList, speedExp, hansonpayer, stackValidator, decimalRegExp, isAgent) {
        var columnsval = [ {
            data : 'defaultcheckBoxId',
            type : 'checkbox',
        }, 
        {
            data: 'quotationNo',
            type: 'autocomplete',
            width: 120,
            strict: true,
            allowInvalid: true,
            source: quotationList || []
        },
        
        {
            data : 'mlo',
            type : 'autocomplete',
            source : mloList,
            strict : true,
            allowInvalid : true
        }, {
            data : 'stackCode',
            type : 'autocomplete',
            source : hansonstackList,
            validator : stackValidator,
            allowInvalid : true,
//            readOnly : isAgent
        }, {
            data : 'pol',
            type : 'autocomplete',
            source : polListhands,
            strict : true,
            allowInvalid : true
        },
        
        {
            data : 'poliso',
            type : 'autocomplete',
            source : portIsoSourceList,
            strict : true,
            allowInvalid : true,
            readOnly : true
        },
//        {
//            data : 'pod',
//            type : 'autocomplete',
//            source : podListhands,
//            strict : true,
//            allowInvalid : true
//        },
        
        {
            data : 'pod',
            type : 'autocomplete',
            strict : true,
            allowInvalid : true,
            // Replace the static 'source: podListhands' with this dynamic function:
            source: function(query, process) {
                var instance = this.instance;
                var row = this.row;
                var currentPol = instance.getDataAtRowProp(row, 'pol');
                
                // If POL is empty or doesn't have a sequence, return all PODs
                if (!currentPol || currentPol.indexOf('-') === -1) {
                    process(podListhands);
                    return;
                }
                
                var polSeq = parseInt(currentPol.split('-')[0], 10);
                if (isNaN(polSeq)) {
                    process(podListhands);
                    return;
                }
                
                // Filter out PODs that have a lower or equal sequence number
                var validPods = podListhands.filter(function(podItem) {
                    if (podItem.indexOf('-') === -1) return true; 
                    var podSeq = parseInt(podItem.split('-')[0], 10);
                    return !isNaN(podSeq) && podSeq > polSeq;
                });
                
                process(validPods);
            }
        },
        
        {
            data : 'podiso',
            type : 'autocomplete',
            source : portIsoSourceList,
            strict : true,
            allowInvalid : true,
            readOnly : true
        },{
            data : 'fpod',
            type : 'autocomplete',
            source : hansonfpodList,
            strict : true,
            allowInvalid : true
        },
        
        {
            data : 'fpodiso',
            type : 'autocomplete',
            source : portIsoSourceList,
            strict : true,
            allowInvalid : true,
            readOnly : true
        },{
            data : 'slotShortName',
            type : 'autocomplete',
            source : hansonslotList,
            strict : true,
            allowInvalid : true
        }, {
            data : 'subslotShortName',
            type : 'autocomplete',
            source : hansonsubslotList,
            strict : true,
            allowInvalid : true
        }, {
            data : 'm20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'm40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'm45',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'd20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'd40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'd45',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'r20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'r40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'oog20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'oog40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'ri20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'ri40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'flexi20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'flexi40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'im51_20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'im51_40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'oogsl',
            type : 'numeric',
            validator : speedExp,         
            allowInvalid : false
        }, {
            data : 'totTues',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false,
            readOnly : true
        }, {
            data : 'weight',
            type : 'numeric',
            validator : decimalRegExp,
            format : '0.000',
            allowInvalid : false
        }, {
            data : 'mh40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'dh40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'rh40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'di20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'di40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'di45',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'mi20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'mi40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'odo20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'odo40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'oogi20',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'oogi40',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        }, {
            data : 'special',
            type : 'autocomplete',
            strict : false,
            allowInvalid : true,
            source : [ "One-Off Rate",    "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
            "BREAKBULK","VESSEL SKIPPING","SPECIAL RATE","OVERWEIGHT UNITS","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL",
            "GWADAR","WET BLUE SHIPMENTS","MIXED IMCO","REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",
            "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",
            "ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO","AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()
        }, 
        
        {
            data : 'billingTerms',
            type : 'autocomplete',
            strict : false,
            allowInvalid : true,
            source : [  "SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR","WET BLUE SHIPMENTS", "MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls"].sort()
        },
        {
            data : 'remarks'
        }, {
            data : 'wo',
          
        }, {
            data : 'invoiceToShort',
            type : 'autocomplete',
            source : hansonpayer,
            strict : true,
            allowInvalid : false,
            allowEmpty : true,
            width: 200, 
            trimDropdown: false, 
            wordWrap: false, 
            className: "htLeft htMiddle"
        },
        {
            data : 'payerLocation',
            type : 'text',
            readOnly: true,
            width: 150
        },
        {
            data : 'payerType',
            type : 'text',
            readOnly: true,
            width: 120
        },
        {
            data : 'payerEmail',
            type : 'text',
            readOnly: true,
            width: 150
        },
        {
            data : 'imCharge',
            type : 'autocomplete',
            strict : false,
            allowInvalid : true,
            source : [ "DIRECT", "IN-DIRECT" ]
        }, {
            data : 'shipment',
            type : 'autocomplete',
            strict : true,
            allowInvalid : true,
            source : [ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO", "CY/TK", "TK/CY" ].sort()
        }, ];

        return columnsval;
    }
    this.getHandsonTotalValidation = function(bookingHandson, $filter) {
        var isDuplicate = true;
        var data = bookingHandson.getData();
        var specialArr = [];
        specialArr.push("SPECIAL RATE");
        specialArr.push("Multi Agent");
        specialArr.push("Correction Adv.")
        specialArr.push("DF");
        var flagArr = [];
        flagArr.push(0);
        flagArr.push(1);
        // specialArr.push("Diff Agents");
        // specialArr.push("Diff Ex.Vsls");
        var errorArr = [];
        for ( var i = 0; i < data.length; i++) {
            var rowObj = data[i];
            if (rowObj.mlo != null && rowObj.mlo != '') {
                var rowNum = "Row #" + (Number(i) + 1);
                var slot = rowObj.slotShortName ? rowObj.slotShortName.trim() : "";
                var stack = rowObj.stackCode ? rowObj.stackCode.trim() : "";
                var special = rowObj.special ? rowObj.special : "";
                var shipment = rowObj.shipment ? rowObj.shipment : "";
                var specialIndex = specialArr.indexOf(special);
                var transFlag = rowObj.transhipmentFlag;
                var selectedList = $filter('filter')(data, {
                    mlo : rowObj.mlo
                }, true);
                var remarks =rowObj.remarks ? rowObj.remarks.trim() : "";
                var duplicateObj = $filter('filter')(selectedList, {
                    shipment : rowObj.shipment,
                    stackCode : rowObj.stackCode,
                    pol : rowObj.pol,
                    pod : rowObj.pod,
                    fpod : rowObj.fpod,
                    invoiceTo : rowObj.invoiceTo,
                    slotShortName : rowObj.slotShortName,
                    subslotShortName : rowObj.subslotShortName,
                    special : rowObj.special,
                    mlo : rowObj.mlo,
                    billingTerms :rowObj.billingTerms
                }, true);
                if (duplicateObj.length > 1 && slot.toUpperCase() == 'MARSALINER' && stack.toUpperCase() != 'VERESK' && specialIndex == -1 && shipment.toUpperCase() != 'CY/FO' && remarks.toUpperCase() != 'BUNDLE' &&  flagArr.indexOf(transFlag) > -1) {
                    var isSecondLeg = true;
                    for ( var k in duplicateObj) {
                        if (flagArr.indexOf(duplicateObj[k].transhipmentFlag) > -1) {
                            isSecondLeg = false;
                        } else {
                            isSecondLeg = true;
                            break;
                        }
                    }
                    if (!isSecondLeg) {
                        isDuplicate = false;
                        errorArr.push(rowNum);
                    }
                    // break;
                }
            }
            if (!isDuplicate) {
                // break;
            }
        }
        console.log(errorArr + "errorArr");
        console.log(errorArr.join());
        isDuplicate = errorArr.length === 0 ? true : false;
        return errorArr;
    }

    this.deleteBookingRequest = function(bookingHandson, index, amount) {
        var data = bookingHandson.getData();
        var deleteList = [];
        for ( var i = index; i < index + amount; i++) {
            if (data[i].approvedBy != 'Y') {
                deleteList.push(data[i]);
            } else {
                deleteList = [];
            }
        }
        console.log(deleteList);
        return deleteList;
    }

    this.checkValidStack = function(stackList, hansonstackList) {
        var isValid = true;
        for ( var stack in stackList) {
            var cellvalue = stackList[stack].toUpperCase().trim();
            isValid = hansonstackList.indexOf(cellvalue) > -1 ? true : false;
            if (!isValid) {
                break;
            }
        }
        if (isValid) {
            var sorted_arr = stackList.sort();
            for ( var i = 0; i < stackList.length - 1; i++) {
                if (sorted_arr[i + 1] == sorted_arr[i]) {
                    isValid = false;
                    break;
                }
            }
        }
        return isValid;
    }
    this.getBookingJson = function() {
        var json = {
            defaultcheckBoxId : false,
            quotationNo: '',
            mlo : '',
            pol : '',
            poliso : '',
            pod : '',
            podiso : '',
            fpod : '',
            fpodiso : '',
            portCode : '',
            slotShortName : '',
            subslotShortName : '',
            m20 : 0,
            m40 : 0,
            m45 : 0,
            d20 : 0,
            d40 : 0,
            d45 : 0,
            r20 : 0,
            r40 : 0,
            oog20 : 0,
            oog40 : 0,
            ri20 : 0,
            ri40 : 0,
            flexi20 : 0,
            flexi40 : 0,
            im51_20 : 0,
            im51_40 : 0,
            oogsl : 0,
            totTues : 0,
            weight : 0,
            mh40 : 0,
            dh40 : 0,
            rh40 : 0,
            di20 : 0,
            di40 : 0,

            di45 : 0,

            mi20 : 0,
            mi40 : 0,

            odo20 : 0,
            odo40 : 0,

            oogi20 : 0,
            oogi40 : 0,

            special : '',
            billingTerms: '',
            remarks : '',
            wo : '',
            stack : '',
            invoiceToShort : '',
            payerLocation : '',
            payerType : '',
            payerEmail : '',
            imCharge : '',
            shipment : '',
            approvedBy : '',
            transhipmentFlag : 0,
            draftVal : 'DRAFT'

        };
        return json;
    }
    this.getBookingJsonForOnePol = function(polArr) {
        var json = {
            defaultcheckBoxId : false,
            quotationNo: '',
            mlo : '',
            pol : polArr,
            poliso : portIsoMap[getPortCode(polArr)] || '',
            pod : '',
            podiso : '',
            fpod : '',
            fpodiso : '',
            portCode : '',
            slotShortName : '',
            subslotShortName : '',
            m20 : 0,
            m40 : 0,
            m45 : 0,
            d20 : 0,
            d40 : 0,
            d45 : 0,
            r20 : 0,
            r40 : 0,
            oog20 : 0,
            oog40 : 0,
            ri20 : 0,
            ri40 : 0,
            flexi20 : 0,
            flexi40 : 0,
            im51_20 : 0,
            im51_40 : 0,
            oogsl : 0,
            totTues : 0,
            weight : 0,
            mh40 : 0,
            dh40 : 0,
            rh40 : 0,
            di20 : 0,
            di40 : 0,

            di45 : 0,

            mi20 : 0,
            mi40 : 0,

            odo20 : 0,
            odo40 : 0,

            oogi20 : 0,
            oogi40 : 0,

            special : '',
            billingTerms: '',
            remarks : '',
            wo : '',
            stack : '',
            invoiceToShort : '',
            imCharge : '',
            shipment : '',
            approvedBy : '',
            transhipmentFlag : 0,
            draftVal : 'DRAFT'

        };
        return json;
    }

    this.getColHeaders = function() {
        var header = [ 'Load', 'Quot', 'Cust', 'STACK', 'POL','POL ISO', 'POD','POD ISO', 'FPOD','FPOD ISO', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'FLEXI 20', 'FLEXI 40', 'IM51 20', 'IM51 40', 'SLOT LOSS', 'TOTAL TEUS', 'WEIGHT', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'SPECIAL CONDITIONS','BILLING TERMS', 'REMARKS', 'WO', 'INVOICE TO','PAYER LOCATION','PAYER CREDIT TERM','PAYER EMAIL', 'IM CHARGE', 'SHIPMENT' ];
        return header;
    }
    this.getColWidths = function() {
        return [ 100,150, 150, 150, 150, 150, 150, 150,150,150,150,150, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 70, 70, 70, 70, 70, 90, 70, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 150, 500, 80, 80, 80, 80,80,80,80, 80 ,80];
    }

    this.loadSelectedPol = function(bookingHandson, selectedPol) {
        if (totalBookingData.length == 0) {
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = bookingHandson.getData();
        if (data.length > 0) {
            for ( var i = 0; i < data.length; i++) {
                var rowObj = data[i];
                if (rowObj.totTues == 0 || rowObj.totTues == null) {
                    rowObj.pol = selectedPol;
                }
            }
        } else {
            var tempObj = angular.copy(this.getBookingJson());
            tempObj.pol = selectedPol;
            for ( var i = 0; i < 15; i++) {
                data.push(angular.copy(tempObj));
            }
        }

        bookingHandson.loadData(data);
        return data;
    }

    this.loadSelectedPod = function(bookingHandson, selectedPod) {
        if (totalBookingData.length == 0) {
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = bookingHandson.getData();
        if (data.length > 0) {
            for ( var i = 0; i < data.length; i++) {
                var rowObj = data[i];
                if (rowObj.totTues == 0 || rowObj.totTues == null) {
                    rowObj.pod = selectedPod;
                    var res = selectedPod.split("-");
                    rowObj.fpod = res[1];
                    console.log(res[1]);
                }
            }
        } else {
            var tempObj = angular.copy(this.getBookingJson());
            tempObj.pod = selectedPod;
            for ( var i = 0; i < 15; i++) {
                data.push(angular.copy(tempObj));
            }
        }

        bookingHandson.loadData(data);
        return data;
    }

    this.filterPolPodBased = function(bookingHandson, selectedPol, selectedPod, $filter) {
        if (totalBookingData.length == 0) {
            totalBookingData = angular.copy(bookingHandson.getData());
        }

        var data = angular.copy(totalBookingData);
        if (selectedPol.length > 0 && selectedPod != null && selectedPol != "" && selectedPod != "") {
            var filteredList = $filter('filter')(data, {
                pol : selectedPol,
                pod : selectedPod
            }, true);
            if (filteredList.length > 0) {
                bookingHandson.loadData(filteredList);
            } else {
                bookingHandson.loadData([]);
            }
        } else if (selectedPol.length > 0 && selectedPol != "") {
            var polLs = [];
            for ( var pol in selectedPol) {
                var polBasedFilteredList = $filter('filter')(data, {
                    pol : selectedPol[pol]
                }, true);
                if (polBasedFilteredList != undefined) {
                    polLs = polLs.concat(polBasedFilteredList);
                }
            }
            if (polLs.length > 0) {
                bookingHandson.loadData(polLs);
            } else {
                bookingHandson.loadData([]);
            }

        } else if (selectedPod != null && selectedPod != "") {
            var podBasedFilteredList = $filter('filter')(data, {
                pod : selectedPod
            }, true);
            if (podBasedFilteredList.length > 0) {
                bookingHandson.loadData(podBasedFilteredList);
            } else {
                bookingHandson.loadData([]);
            }
        }
    }
    this.filterSlotBased = function(bookingHandson, selectedPod, slot, $filter) {
        if (totalBookingData.length == 0) {
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = angular.copy(totalBookingData);
        if (slot != "") {
            var filteredList = $filter('filter')(data, {
                pod : selectedPod,
                slotShortName : slot
            }, true);
            if (filteredList.length > 0) {
                bookingHandson.loadData(filteredList);
            } else {
                bookingHandson.loadData([]);
            }
        }
    }
    this.loadUnFilteredList = function(bookingHandson, $filter) {
        if (totalBookingData.length == 0) {
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        var data = angular.copy(totalBookingData);
        for ( var index in data) {
            if (typeof data[index].bookingDetailId === "undefined") {
                data[index]["bookingDetailId"] = null;
            }
        }
        var tempBookedList = angular.copy(bookingHandson.getData());
        for ( var i = 0; i < tempBookedList.length; i++) {
            var rowObj = tempBookedList[i];
            if (rowObj.totTues == null || rowObj.totTues == 0 && rowObj.mlo != null) {
                rowObj.totTues = this.getBookingTotalTues(bookingHandson, i);
                bookingHandson.setDataAtRowProp(i, 'totTues', rowObj.totTues, 'loadData');
            }
            var filteredObj = $filter('filter')(data, {
                bookingDetailId : rowObj.bookingDetailId
            }, true)[0];
            if (filteredObj != undefined && rowObj.totTues != null && rowObj.bookingDetailId != null) {
                var index = data.indexOf(filteredObj);
                totalBookingData[index] = rowObj;
            } else if (rowObj.totTues != null && rowObj.mlo != null && rowObj.pol != null && rowObj.pod != null && rowObj.mlo != '' && rowObj.pol != '' && rowObj.pod != '') {
                var filterObj = $filter('filter')(data, {
                    totTues : null
                }, true)[0];
                if (filterObj == undefined) {
                    var filterObj = $filter('filter')(data, {
                        totTues : 0,
                        mlo : ""
                    }, true)[0];
                }
                var index = data.indexOf(filterObj);
                if (rowObj.bookingDetailId == null && rowObj.totTues != 0) {
                    var tempIndex = angular.copy(index);
                    filterObj = $filter('filter')(data, {
                        bookingDetailId : null,
                        mlo : rowObj.mlo,
                        stackCode : rowObj.stackCode,
                        pol : rowObj.pol,
                        pod : rowObj.pod,
                        fpod : rowObj.fpod
                    }, true)[0];
                    // if(filterObj == undefined){ filterObj =
                    // $filter('filter')(data, { bookingDetailId:undefined,mlo:
                    // rowObj.mlo,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod
                    // }, true)[0];}
                    index = data.indexOf(filterObj);
                    if (index > -1) {
                        totalBookingData[index] = rowObj;
                        data[index] = rowObj;
                    } else {
                        if (tempIndex > -1) {
                            totalBookingData[tempIndex] = rowObj;
                            data[tempIndex].totTues = 0;
                            data[tempIndex].mlo = rowObj.mlo;
                        } else {
                            totalBookingData.push(rowObj);
                        }
                    }
                } else if (index > -1 && rowObj.totTues != 0 || rowObj.mlo != null) {
                    filterObj = $filter('filter')(data, {
                        bookingDetailId : null,
                        mlo : rowObj.mlo,
                        stackCode : rowObj.stackCode,
                        pol : rowObj.pol,
                        pod : rowObj.pod,
                        fpod : rowObj.fpod
                    }, true)[0];
                    // if(filterObj == undefined){ filterObj =
                    // $filter('filter')(data, { bookingDetailId:undefined,mlo:
                    // rowObj.mlo,stackCode:rowObj.stackCode,pol:rowObj.pol,pod:rowObj.pod,fpod:rowObj.fpod
                    // }, true)[0];}
                    index = data.indexOf(filterObj);
                    if (index > -1) {
                        totalBookingData[index] = rowObj;
                    } else {
                        totalBookingData.push(rowObj);
                    }
                } else {
                    totalBookingData.push(rowObj);
                }
            }
        }
        bookingHandson.loadData(totalBookingData);
    }

    this.clearDeleteRecords = function(bookingHandson, position, amount) {
        if (totalBookingData.length == 0) {
            totalBookingData = angular.copy(bookingHandson.getData());
        }
        totalBookingData.splice(position, amount);
    }
    this.initBookingTotalData = function(bookingHandson) {
        for ( var i = 0; i < bookingHandson.countRows(); i++) {
            bookingHandson.setDataAtRowProp(i, 'poliso', portIsoMap[getPortCode(bookingHandson.getDataAtRowProp(i, 'pol'))] || '', 'syncPortIso');
            bookingHandson.setDataAtRowProp(i, 'podiso', portIsoMap[getPortCode(bookingHandson.getDataAtRowProp(i, 'pod'))] || '', 'syncPortIso');
            bookingHandson.setDataAtRowProp(i, 'fpodiso', portIsoMap[getPortCode(bookingHandson.getDataAtRowProp(i, 'fpod'))] || '', 'syncPortIso');
        }
        totalBookingData = angular.copy(bookingHandson.getData());
    }
    this.checkBookingAvailable = function(bookingHandson, $filter) {
        var data = angular.copy(bookingHandson.getData());
        var filterObj = $filter('filter')(data, {
            mlo : !null
        }, true)[0];
        var index = data.indexOf(filterObj);
        return filterObj != undefined ? true : false;
    }

    this.getPolBasedBookings = function(bookingFilter) {
        var bookingData = $q.defer();
        $http.post('booking/request/polBasedVoyage', bookingFilter).success(function(bookResultBean) {
            if (bookResultBean.success = true) {
                console.log(bookResultBean);
                bookingData.resolve(bookResultBean);
            } else {
                bookingData.reject;
            }
        }).error(function(data) {
            bookingData.reject;
        });
        return bookingData.promise;
    }
    this.getBookingVessel = function(bookingFilter) {
        var bookingData = $q.defer();
        $http.post('booking/request/getVslVoy?bookReqId=' + bookingFilter).success(function(bookResultBean) {
            if (bookResultBean.success = true) {
                bookingData.resolve(bookResultBean);
            } else {
                bookingData.reject;
            }
        }).error(function(data) {
            bookingData.reject;
        });
        return bookingData.promise;
    }

    this.getMloInit = function(bookingHandson) {
        var instance = bookingHandson;
        var data = instance.getData();
        var pol, pod, mlo, bookingDtlID;
        for ( var row = 0; row < data.length; row++) {
            pol = data[row].pol;
            pod = data[row].fpod;
            mlo = data[row].mlo;
            bookingDtlID = data[row].bookingDetailId;
            
            // ADDED: Fetch Payer Details Automatically for existing records loaded in table
            if (data[row].invoiceToShort) {
                // Using an IIFE to capture the current row index inside the async HTTP request
                (function(r, payerCode) {
                    $http.get('booking/request/getPayerDetails?payerCode=' + encodeURIComponent(payerCode))
                    .success(function(response) {
                        if (response) {
                            var typeMap = { 'P': 'Prior Loading', 'C': 'Credit', 'D': 'Deposit Cheque' };
                            var formattedType = typeMap[response.payer_type] || response.payer_type || '';
                            instance.setDataAtRowProp(r, 'payerLocation', response.payer_location || '', 'loadData');
                            instance.setDataAtRowProp(r, 'payerType', formattedType, 'loadData');
                            instance.setDataAtRowProp(r, 'payerEmail', response.payer_email || '', 'loadData');
                        }
                    });
                })(row, data[row].invoiceToShort);
            }
        }
        instance.render();
    }

    this.getPayerForMlo = function(value, row, instance) {
        console.log("new value")
          console.log(value)
        var payer = $q.defer();
        $http.post('booking/request/fetchpayerCode?ml=' +  encodeURIComponent(value)).success(function(data) {
            console.log("data changed")
            console.log(data)
            if (data.success = true) {
                var options = data;
                var cellProperties = instance.getCellMeta(row, 44);
                cellProperties.source = options;
                payer.resolve(data);
            } else {
                payer.reject;
            }
        }).error(function(data) {
            payer.reject;
        });
        return payer.promise;
    }

    this.getPayerForPOD = function(pod, pol, mlo, bookingDtlID, row, instance) {
        console.log("new value")
          console.log(pod)
        var payer = $q.defer();
        //$http.post('booking/request/fetchpayerCode?ml=' +  encodeURIComponent(value)).success(function(data) {
		$http.get('booking/request/fetchpayerCodePOD?pol=' + pol + "&pod=" + pod + "&mlo=" + mlo+ "&bookDtlID=" + bookingDtlID).success(function(data) {

            console.log("data changed")
            console.log(data)
            if (data.success = true) {
                var options = data;
                var cellProperties = instance.getCellMeta(row, 44);
                cellProperties.source = options;
                payer.resolve(data);
            } else {
                payer.reject;
            }
        }).error(function(data) {
            payer.reject;
        });
        return payer.promise;
    }

    this.onChangeMloPayer = function(changes, source, bookingHandson, logger, voyageNo) {
     
        if (!changes) {
            return;
        }
        var instance = bookingHandson;
        var serInit = this;
        changes.forEach(function(change) {
	var instance = bookingHandson;
        var data = instance.getData();
            var row = change[0];
            var col = change[1];
            var newValue = change[3];
            var bookingDtlID = data[row].bookingDetailId;
            var cellProperties, options;
            
            
//            if (col == 'fpod') {
//             	var pol, mlo;
//				pol = bookingHandson.getDataAtRowProp(row, 'pol');
//				mlo = bookingHandson.getDataAtRowProp(row, 'mlo');
//                cellProperties = instance.getCellMeta(row, 43);
//                //serInit.getPayerForMlo(newValue, row, instance);
//                serInit.getPayerForPOD(newValue, pol, mlo, bookingDtlID, row, instance);
////                instance.render();
//                debugger;
//            } else 
//            	if (col == 'invoiceToShort' && newValue) {
//               
////                cellProperties = instance.getCellMeta(row, 43);
//            	var colIndex = instance.propToCol('invoiceToShort');
//            	cellProperties = instance.getCellMeta(row, colIndex);
////                var invoiceList = cellProperties.source;
////                if (invoiceList.indexOf(newValue) == -1) {
////                    logger.logError("Please Select a valid  Invoice To ");
////                    bookingHandson.setDataAtRowProp(row, 'invoiceToShort', '', 'loadData');
////                }
//                
//                var invoiceList = cellProperties.source;
//
//                if (!invoiceList || !Array.isArray(invoiceList)) {
//                    console.warn("Invoice source not ready");
//                    return;
//                }
//
//                if (invoiceList.indexOf(newValue) === -1) {
//                    logger.logError("Please Select a valid Invoice To");
//                    bookingHandson.setDataAtRowProp(row, 'invoiceToShort', '', 'loadData');
//                }
//                
//            }
            
            
            if (col == 'invoiceToShort' && newValue) {
                var colIndex = instance.propToCol('invoiceToShort');
                cellProperties = instance.getCellMeta(row, colIndex);
                var invoiceList = cellProperties.source;

                if (!invoiceList || !Array.isArray(invoiceList)) {
                    console.warn("Invoice source not ready");
                    return;
                }

                if (invoiceList.indexOf(newValue) === -1) {
                    logger.logError("Please Select a valid Invoice To");
                    instance.setDataAtRowProp(row, 'invoiceToShort', '', 'loadData');
                    instance.setDataAtRowProp(row, 'payerLocation', '', 'loadData');
                    instance.setDataAtRowProp(row, 'payerType', '', 'loadData');
                    instance.setDataAtRowProp(row, 'payerEmail', '', 'loadData');
                } else {
                    // Fetch details from backend
                    $http.get('booking/request/getPayerDetails?payerCode=' + encodeURIComponent(newValue))
                    .success(function(response) {
                        if (response) {
                            // Map the payer type logic
                            var typeMap = {
                                'P': 'Prior Loading',
                                'C': 'Credit',
                                'D': 'Deposit Cheque'
                            };
                            var formattedType = typeMap[response.payer_type] || response.payer_type || '';

                            instance.setDataAtRowProp(row, 'payerLocation', response.payer_location || '', 'loadData');
                            instance.setDataAtRowProp(row, 'payerType', formattedType, 'loadData');
                            instance.setDataAtRowProp(row, 'payerEmail', response.payer_email || '', 'loadData');

                            // Validation pop-up if email is missing
                            if (formattedType === 'Prior Loading' && (!response.payer_email || response.payer_email.trim() === '')) {
                                ngDialog.openConfirm({
                                    template: '<div class="modal-header" style="color:red;"><b>WARNING</b></div>' +
                                              '<div class="modal-body">' +
                                              '<p>The payer does not have an email, so I am unable to generate a Proforma invoice.</p>' +
                                              '<p>If you click the <b>"Yes"</b> button, I will remove the row.</p>' +
                                              '<p>If you click the <b>"No"</b> button, Please add the Payermail on the Payer master screen.</p>' +
                                              '</div>' +
                                              '<div class="modal-footer">' +
                                              '<button class="btn btn-primary" ng-click="confirm(1)">Yes (Remove Row)</button>' +
                                              '<button class="btn btn-danger" ng-click="closeThisDialog(0)">No (Keep Row)</button>' +
                                              '</div>',
                                    plain: true,
                                    showClose: false,
                                    closeByEscape: false,
                                    closeByDocument: false
                                }).then(function () {
                                    // User clicked Yes -> Remove the row
                                    instance.alter('remove_row', row);
                                }, function () {
                                    // User clicked No -> Row stays, but backend save validation will catch it.
                                });
                            } else if (!response.payer_email || response.payer_email.trim() === '') {
                                // Standard missing email warning for other payer types
                                logger.logError("Payer Finance Email is missing for the selected invoice to: " + newValue);
                            }
                        }
                    }).error(function() {
                        logger.logError("Error retrieving payer details.");
                    });
                }
            }
            
  
            
            if (col === 'quotationNo' && newValue) {
            	var currentVoyage = voyageNo;

                $http.get('booking/request/getQuotationDetails', { 
                    params: { 
                        quotNo: newValue, 
                        voyage: currentVoyage 
                    } 
                })
                .success(function(result) {
                    if (result.success && result.lQuotationBean && result.lQuotationBean.length > 0) {
                        var details = result.lQuotationBean[0];
                        
                        $timeout(function() {
                            instance.setDataAtRowProp(row, 'mlo', details.mlo, 'loadData');
                            
                            instance.setDataAtRowProp(row, 'pod', details.pod, 'loadData');
                            
                            // Extract FPOD from the concatenated POD string
                            if (details.pod) {
                                var podParts = details.pod.split('-');
                                var fpodVal = podParts.length > 1 ? podParts[1] : details.pod;
                                instance.setDataAtRowProp(row, 'fpod', fpodVal, 'loadData');
                            }

                            // Handle Special Condition for One-Off rates
                            if (details.quotationType === 'ONEOFF') {
                                instance.setDataAtRowProp(row, 'special', 'One-Off Rate', 'loadData');
                            }

                            instance.render();
                        });
                    } else {
                        logger.logError("No details found for Quotation: " + newValue);
                    }
                });
            }
            
        });
    }
    this.getPolBasedDraftBookings = function(bookingFilter) {
        var bookingData = $q.defer();
        $http.post('booking/request/poldraftBasedVoyage', bookingFilter).success(function(bookResultBean) {
            console.log("on click ret draft")
            debugger;
            console.log(bookResultBean)
            if (bookResultBean.success = true) {
                bookingData.resolve(bookResultBean);
            } else {
                bookingData.reject;
            }
        }).error(function(data) {
            bookingData.reject;
        });
        return bookingData.promise;
    }

});

(function(Handsontable) {

    Handsontable.editors.AutocompleteEditor.prototype.updateChoicesList = function(choices) {
        var queryVal = '';
        if (this.getValue().indexOf(',') > -1) {
            queryVal = this.getValue().split(",").pop();
        } else {
            queryVal = this.getValue();
        }
        var pos = Handsontable.Dom.getCaretPosition(this.TEXTAREA), endPos = Handsontable.Dom.getSelectionEndPosition(this.TEXTAREA);

        var textPos = Handsontable.Dom.getCaretPosition(this.TEXTAREA);
        pos = this.TEXTAREA.value.indexOf(',') > -1 ? 0 : pos;

        var currentCellValue = !queryVal.trim() ? '' : queryVal;
        console.log(currentCellValue);
        var orderByRelevance = Handsontable.editors.AutocompleteEditor.sortByRelevance(currentCellValue.trim(), choices, this.cellProperties.filteringCaseSensitive);
        var highlightIndex;

        /* jshint ignore:start */
        if (this.cellProperties.filter != false) {
            var sorted = [];
            for ( var i = 0, choicesCount = orderByRelevance.length; i < choicesCount; i++) {
                sorted.push(choices[orderByRelevance[i]]);
            }
            highlightIndex = 0;
            choices = sorted;
        } else {
            highlightIndex = orderByRelevance[0];
        }
        /* jshint ignore:end */
        this.choices = choices;

        this.htEditor.loadData(Handsontable.helper.pivot([ choices ]));

        this.updateDropdownHeight();
        if (this.cellProperties.strict === true) {
            this.highlightBestMatchingChoice(highlightIndex);
        }

        this.instance.listen();
        this.TEXTAREA.focus();
        Handsontable.Dom.setCaretPosition(this.TEXTAREA, textPos, (pos != endPos ? endPos : void 0));
    }

    Handsontable.editors.AutocompleteEditor.prototype.queryChoices = function(query) {

        this.query = query.indexOf(',') > -1 ? '' : query;
        query = this.query.trim();

        if (typeof this.cellProperties.source == 'function') {
            var that = this;

            this.cellProperties.source(query, function(choices) {
                that.updateChoicesList(choices);
            });
        } else if (Array.isArray(this.cellProperties.source)) {

            var choices;
            if (!query || this.cellProperties.filter === false) {
                choices = this.cellProperties.source;
            } else {

                var filteringCaseSensitive = this.cellProperties.filteringCaseSensitive === true;
                var lowerCaseQuery = query.toLowerCase().trim();

                choices = this.cellProperties.source.filter(function(choice) {

                    if (filteringCaseSensitive) {
                        return choice.indexOf(query) != -1;
                    } else {
                        return choice.toLowerCase().indexOf(lowerCaseQuery) != -1;
                    }

                });
            }
            this.updateChoicesList(choices);
        } else {
            this.updateChoicesList([]);
        }

    };

}(Handsontable))
