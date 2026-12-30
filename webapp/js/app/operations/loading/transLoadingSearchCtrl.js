'use strict';
/*
 * app.filter('sumBykey', function () { return function (data, key) { if (typeof
 * (data) === 'undefined' || typeof (key) === 'undefined') { return 0; } var sum =
 * 0; for (var i = data.length - 1; i >= 0; i--) { sum +=
 * parseInt(data[i][key]); }
 * 
 * return sum; }; });
 */
app.filter('sumByKey', function() {
    return function(data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += isNaN(parseFloat(data[i][key])) ? 0 : parseFloat(data[i][key]);
        }

        return sum;
    };
});
app.controller('transLoadingSearchCtrl', function(sharedProperties, $timeout, validationService, toaster, $scope, $rootScope, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $controller) {
    $scope.rowCollection = [];
    $scope.transhipmentLoading = {
        pot : '',
        fpod : '',
        exvoyage : '',
        finalpod : '',

    };

    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        enableCaseInsensitiveFiltering : true,
        disableIfEmpty : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $scope.portList = [];
    $scope.voyageList = [];
    /*
     * $http.post('app/transLoading/getExvoyage').success(function(data) {
     * if(data.podSeqList[0].id !='null' && data.podSeqList[0].id !=null &&
     * data.podSeqList[0].id !='') $scope.voyageList = data.podSeqList;
     * 
     * 
     * }).error(function(data) { logger.logError("Error Please Try Again"); });
     */
    $scope.helpVideo = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'TransLoadingSearchHelpModal',
            scope : $scope,
            controller : $controller('TransLoadingSearchHelpCtrl', {
                $scope : $scope
            })
        });
    };
    $scope.polList = [];
    $http.get('app/Quotation/getPort').success(function(datas) {
        $scope.portList = datas.lQuotationBean;

     /*   angular.forEach(datas.lQuotationBean, function(value, key) {
            $scope.polList.push(value.id);
        });
*/
     
    }).error(function(data) {

    });
    
    
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        angular.forEach(datas, function(value, key) {
            $scope.polList.push(value.id);
        });
        
        $timeout(function() {
            $('#pol').multiselect('deselectAll', false);
            $('#pol').multiselect('updateButtonText');
            $("#pol").multiselect('rebuild');

        }, 2, false);
    }).error(function(datas) {
    });

    $scope.getPopupData = function() {

        var length = $scope.rowCollection.length;

        if (length == 0) {

            $http.post('app/transLoading/popUpvalue').success(function(data) {

                angular.forEach(data.transhipmentLoading, function(bean, idx) {

                    var object = {
                        pot : bean.pol,
                        fpod : bean.pod,
                        finalpod : bean.fpod
                    };

                    $scope.rowCollection.push(object);
                });

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        // save the contact form
        ngDialog.openConfirm({
            template : 'helpDialogBox',
            scope : $scope
        // Pass the scope object if you need to access in the template
        }).then(function(value) {

        }, function(value) {
            // Cancel or do nothing
        });

    }
    $scope.popupvalue = function(popvalue) {
        var arr = [];
        arr.push("string:" + popvalue.pot);

        $('#pol').multiselect('deselectAll', false);
        $('#pol').multiselect('updateButtonText');
        $("#pol").multiselect('rebuild');

        $scope.transhipmentLoading.fpod = popvalue.fpod;
        $scope.transhipmentLoading.finalpod = popvalue.finalpod;
        $('#pol').multiselect('select', arr);
        arr = [];
        arr.push(popvalue.pot);

        $scope.pot = arr;
        ngDialog.close();

    };

    $scope.assignVoyage = function(transhipmentLoadingForm, transhipmentLoading) {
        var warningMsg = "";
        var valid = true;
        if($scope.pot != null && $scope.pot != '' && $scope.pot != undefined){
            $scope.transhipmentLoading.pot = $scope.pot.toString();
        }
       
        if (($scope.transhipmentLoading.fpod == '' || $scope.transhipmentLoading.fpod == null || $scope.transhipmentLoading.fpod == undefined) && ($scope.transhipmentLoading.pot == '' || $scope.transhipmentLoading.pot == null || $scope.transhipmentLoading.pot == undefined)) {
            warningMsg += "<li>Please Select FROM PORT or TO PORT</li>";
            valid = false;
        }
        /*
         * if($scope.transhipmentLoading.pot=='' ||
         * $scope.transhipmentLoading.pot ==null ||
         * $scope.transhipmentLoading.pot ==undefined){ warningMsg += "<li>Please
         * Select POT</li>"; valid=false;
         *  } if($scope.transhipmentLoading.fpod =='' ||
         * $scope.transhipmentLoading.fpod ==null ||
         * $scope.transhipmentLoading.fpod ==undefined){ warningMsg += "<li>Please
         * Select FPOD</li>"; valid=false; $scope.transhipmentLoading.finalpod }
         */if (valid) {
            $location.path('operations/loading/transLoadingSearch/view/' + $scope.transhipmentLoading.pot + '/' + $scope.transhipmentLoading.fpod + '/' + $scope.transhipmentLoading.finalpod + "/" + $scope.transhipmentLoading.exvoyage);
        } else {
            logger.logError("\n" + warningMsg);
            valid = true;
        }

    }
    
    /*
     * $scope.assignVoyage = function(transhipmentLoadingForm,
     * transhipmentLoading) {
     * 
     * 
     * if (new validationService().checkFormValidity(transhipmentLoadingForm)) {
     * $location.path('operations/loading/transLoadingSearch/view/' +
     * $scope.transhipmentLoading.pot + '/' +
     * $scope.transhipmentLoading.fpod+"/"+$scope.transhipmentLoading.exvoyage); }
     * else { toaster.pop('error', "Please fill the required fields",
     * logger.getErrorHtmlNew($scope.transhipmentLoadingForm.$validationSummary),
     * 5500, 'trustedHtml'); }
     *  }
     */

});
app.controller('transLoadingReqContainerCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    $scope.loading = sharedProperties.getObject();
    console.log($scope.loading);
    $scope.addindex = -1
    $scope.transhipdata = [];
    $scope.getSlotData = function(loading) {
        $http.post('app/transLoading/reqslotdata', $scope.loading).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.transhipmentLoading != undefined && data.transhipmentLoading != null && data.transhipmentLoading != 'null' && data.transhipmentLoading != '' && data.transhipmentLoading.length > 0) {
                $scope.transhipdata = data.transhipmentLoading;
            } else {
                logger.logError("Slot message  not  uploaded for 1st leg");
                $state.go('app.operations.loading.transhipmentLoading');
            }

        });
    };
    $scope.selectAll = false;
    $scope.checkAll = function(selectAll, trindex) {
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            row.select = $scope.transhipdata[trindex].selectAll;

        });
    }

    $scope.check = function(trindex) {
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            if (!row.select) {
                $scope.transhipdata[trindex].selectAll = false;
            }

        });
    }
    $scope.opencontainer = function(index) {
        if ($scope.addindex == index) {
            $scope.addindex = -1
        } else {
            $scope.addindex = index
        }
    }
    $scope.getSlotData($scope.loading);

    $scope.saveData = function() {
        $scope.addindex = -1
        var invalid = false
        $scope.obj = {
            transhipmentLoading : $scope.transhipdata
        }
        angular.forEach($scope.transhipdata, function(bean, idx) {
            var containters = parseInt(bean.teus20) + parseInt(bean.teus40);

            var obj = $filter('filter')(bean.slotList, {
                select : true
            });
            if (obj.length != containters) {
                logger.logError("Please select " + containters + " containers");
                invalid = true;
            }

        });

        if (!invalid) {

            $http.post('app/transLoading/insertReqSlotMsg', $scope.obj).success(function(data) {

                logger.logSuccess("Data saved successfully !");
                $state.go('app.operations.loading.transhipmentLoading');
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }

    $scope.cancel = function() {
        $state.go('app.operations.loading.transhipmentLoading');
    }
});

app.controller('transHoldContainerCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {


    var bookingId = $stateParams.bookingId; 
    $scope.transhipdata = [];
    $scope.getSlotData = function(loading) {
        $http.post('app/transLoading/holdslotdata', bookingId).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.transhipmentLoading != undefined && data.transhipmentLoading != null && data.transhipmentLoading != 'null' && data.transhipmentLoading != '' && data.transhipmentLoading.length > 0) {
                $scope.transhipdata = data.transhipmentLoading;                
                if($scope.transhipdata[0].nextvoyageAss){
                    logger.logError("Next voyage already assigned. Please delete the next voyage booking to hold containers");
                    $location.path("/home/dashboard");
                }
                
            } else {
                logger.logError("Container not available in Slot Message");
                $location.path("/home/dashboard");
            }
            
        });
    };
    $scope.selectAll = false;
    $scope.checkAll = function(selectAll, trindex) {
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            row.select = $scope.transhipdata[trindex].selectAll;

        });
    }

    $scope.check = function(trindex) {
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            if (!row.select) {
                $scope.transhipdata[trindex].selectAll = false;
            }

        });
    }
    $scope.opencontainer = function(index) {
        if ($scope.addindex == index) {
            $scope.addindex = -1
        } else {
            $scope.addindex = index
        }
    }
    $scope.getSlotData($scope.loading);

    $scope.saveData = function() {
        $scope.addindex = -1
        var invalid = false
        $scope.obj = {
            transhipmentLoading : $scope.transhipdata
        }
       angular.forEach($scope.transhipdata, function(bean, idx) {
            var obj = $filter('filter')(bean.slotList, {
                select : true
            });
            if (obj==undefined || obj==null || obj.length ==0) {
                logger.logError("No container selected for hold");
                invalid = true;
            }

        });

        if (!invalid) {
            $http.post('app/transLoading/holdContainer', $scope.obj).success(function(data) {

                logger.logSuccess("Container hold successfully !");
                $location.path("/home/dashboard");
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } 

    }

    $scope.cancel = function() {
        $location.path("/home/dashboard");    }

});

app.controller('transLoadingContainerCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    $scope.loading = sharedProperties.getObject();
    console.log($scope.loading);
    $scope.addindex = -1
    $scope.transhipdata = [];
    $scope.getSlotData = function(loading) {
        $http.post('app/transLoading/slotdata', $scope.loading).success(function(data) {
            console.log("data");
            console.log(data);
            if (data.transhipmentLoading != undefined && data.transhipmentLoading != null && data.transhipmentLoading != 'null' && data.transhipmentLoading != '' && data.transhipmentLoading.length > 0) {
                $scope.transhipdata = data.transhipmentLoading;
            } else {
                logger.logError("Slot message  not  uploaded for 1st leg");
                $state.go('app.operations.loading.transhipmentLoading');
            }

        });
    };
    $scope.selectAll = false;
    $scope.checkAll = function(selectAll, trindex) {
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            row.select = $scope.transhipdata[trindex].selectAll;

        });
    }

    $scope.check = function(trindex) {
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            if (!row.select) {
                $scope.transhipdata[trindex].selectAll = false;
            }

        });
    }
    $scope.opencontainer = function(index) {
        if ($scope.addindex == index) {
            $scope.addindex = -1
        } else {
            $scope.addindex = index
        }
    }
    $scope.getSlotData($scope.loading);

    $scope.saveData = function() {
        $scope.addindex = -1
        var invalid = false
        $scope.obj = {
            transhipmentLoading : $scope.transhipdata
        }
        angular.forEach($scope.transhipdata, function(bean, idx) {
            var containters = parseInt(bean.teus20) + parseInt(bean.teus40);

            var obj = $filter('filter')(bean.slotList, {
                select : true
            });
            if (obj.length != containters && !bean.remarks.toUpperCase().includes("BUNDLE")) {
                logger.logError("Please select " + containters + " containers");
                invalid = true;
            }

        });

        if (!invalid) {
            $http.post('app/transLoading/insertSlotMsg', $scope.obj).success(function(data) {

                logger.logSuccess("Data saved successfully !");
                $state.go('app.operations.loading.transhipmentLoading');
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }

    $scope.cancel = function() {
        $state.go('app.operations.loading.transhipmentLoading');
    }
});

app.controller('transLoadingReqViewCtrl', function($scope, $rootScope, validationService, sharedProperties, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

//    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
    $scope.currentURL ="operations/loading/transLoadingSearch/reqview";
    if (window.localStorage.getItem('tsbookingassign') == $scope.currentURL) {
        alert('Window is already opened');

        setTimeout(window.close(), 1000);
    } else {
        window.localStorage.setItem('tsbookingassign', $scope.currentURL);
    }
    $(window).unload(function() {
        localStorage.removeItem('tsbookingassign');
    });
    
    
    $scope.transLoadingList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];

    $scope.transhipmentLoading = {

        vesselId : '',
        voyageId : '',
        polSequence : '',
        podSequence : '',
        pol : '',
        pod : '',
        eta : '',
        etd : ''
    };
    console.log("$stateParams")
    console.log($stateParams)
    var pol = $stateParams.pol;
    var pod = $stateParams.pod;
    var fpod = $stateParams.fpod;

    $scope.multipol = false;
    $scope.transhipmentLoading.pot = $stateParams.pol;
    if ($stateParams.pol.indexOf(",") != -1) {
        pol = $stateParams.pol.split(",").join("','");
        $scope.multipol = true;
    }

    $scope.transhipmentLoading.fpod = $stateParams.pod;
    $scope.transhipmentLoading.finalpod = $stateParams.fpod;
    var exvoyage = $stateParams.exvoyage;
    var obj = {
        pol : pol,
        pod : pod,
        fpod : fpod,
        exvoyage : exvoyage
    }
    $scope.cureobj = [];
    $scope.stackList = [];
    $scope.hansonpol = [];
    $scope.subslotList = [];

    $http.get('booking/request/subslot').success(function(subdatas) {
        var subslot = subdatas.subSlotList;

        angular.forEach(subslot, function(value, key) {
            $scope.subslotList.push(value.slotShortName);

        });

        $http.get('booking/request/stack').success(function(stackdatas) {

            angular.forEach(stackdatas, function(value, key) {
                $scope.stackList.push(value.stackCode);

            });
            $http.post('transbooking/request/fpod').success(function(datas) {
                $scope.polList = datas.fpodList;

                angular.forEach(datas.fpodList, function(value, key) {
                    $scope.hansonpol.push(value.id);

                });
                $scope.calculationdata = [];

                $http.post('app/transLoading/getSplitingData', obj).success(function(data) {
                    if (data.success == true) {

                        data.transhipmentLoading.sort(function(a, b) {
                            var nameA = a.exvoyageNo.toLowerCase(), nameB = b.exvoyageNo.toLowerCase();
                            var nameAM = a.exvoyageNo.toLowerCase(), nameBM = b.exvoyageNo.toLowerCase()
                            if (nameA < nameB) {
                                return -1
                            } // sort string ascending

                            if (nameA > nameB)
                                return 1
                            return 0 // default return value (no sorting)
                        })

                        $scope.cureobj = data.transhipmentLoading;
                        handson(angular.copy(data.transhipmentLoading));
                        $scope.calculationdata = data.transhipmentLoading;
                    } else {
                        logger.logError(data.message);
                        $location.path("/home/dashboard");
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {

            });
        }).error(function(data) {

        });
    }).error(function(data) {

    });

    $http.get('app/transLoading/vessel?pol=' + pol + '&pod=' + pod + '').success(function(data) {
        $scope.vesselList = data.vesselList;

    });

    $scope.$watch('transhipmentLoading.vesselId', function(newValue, oldValue) {
        $scope.transhipmentLoading.voyageId = '';
        $scope.voyageList = [];
        if (newValue != '') {

            $scope.onChangeVessel($scope.transhipmentLoading.vesselId, pol, pod);
        }
    });

    // Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId, pol, pod) {
        $http.get('app/transLoading/voyage?vessel=' + vesselId + '&pol=' + pol + '&pod=' + pod + '').success(function(data) {

            $scope.voyageList = data.voyageList;
            console.log("data.voyageList")
            console.log(data.voyageList)

        });
    };

    $scope.$watch('transhipmentLoading.voyageId', function(newValue, oldValue) {
        $scope.transhipmentLoading.polSeq = '';
        $scope.transhipmentLoading.podSeq = '';
        $scope.transhipmentLoading.eta = '';
        $scope.transhipmentLoading.etd = '';
        $scope.polSeqList = [];
        $scope.podSeqList = [];
        if (newValue != '') {
            $scope.getpolSeqValues($scope.transhipmentLoading.voyageId, pol);
            $scope.getpodSeqValues($scope.transhipmentLoading.voyageId, pod);
        }
    });

    $scope.getpolSeqValues = function(voyageId, pol) {
        $http.get('app/transLoading/getPolSeq?voyageId=' + voyageId + '&pol=' + pol + '').success(function(data) {
            console.log("data-pol values");
            console.log(data);
            $scope.polSeqList = data.polSeqList;
            $scope.polSeqList = data.polSeqList;
            /*
             * console.log("pol seq list test") console.log( $scope.polSeqList)
             * for(var i= 0;i < $scope.polSeqList.length ; i ++ ) {
             * $scope.transhipmentLoading.eta = $scope.polSeqList[i].eta;
             * $scope.transhipmentLoading.etd = $scope.polSeqList[i].etd;
             * console.log("data of eta")
             * console.log($scope.transhipmentLoading.eta) }
             */
        });
    };

    // new mwthod
    $scope.$watch('transhipmentLoading.polSequence', function(newValue, oldValue) {
        if (newValue != '') {
            $scope.getEtaEtdValues($scope.transhipmentLoading.polSequence, pol, $scope.transhipmentLoading.voyageId);
        }
    });

    $scope.getEtaEtdValues = function(polSequence, pol, voyageId) {
        $scope.etaetdlist = [];
        $http.get('app/transLoading/getEtaEtdSeq?voyageId=' + voyageId + '&pol=' + pol + '&polSequence=' + polSequence).success(function(data) {

            $scope.etaetdlist = data.etaetdlist;
            console.log("thu")
            console.log(data)
            for (var i = 0; i < $scope.etaetdlist.length; i++) {
                $scope.transhipmentLoading.eta = $scope.etaetdlist[i].eta;
                $scope.transhipmentLoading.etd = $scope.etaetdlist[i].etd;
                $scope.transhipmentLoading.rotationno=$scope.etaetdlist[i].rotationno;
                console.log("data of eta")
                console.log($scope.transhipmentLoading.eta)
            }
            
            if ($scope.transhipmentLoading.rotationno == 'TBA') {
                var warningMsg = "<li>  Assigning Load Rotation is '" + $scope.transhipmentLoading.rotationno + "'. Not allow to assign the unit. Please update the ROTATION NO in the loaded voyage. </li>";
                logger.logError(warningMsg);

            }
        
        });
    }
    //

    $scope.getpodSeqValues = function(voyageId, pod) {

        $http.get('app/transLoading/getPodSeq?voyageId=' + voyageId + '&pod=' + pod + '').success(function(data) {

            console.log("data-pod values");
            console.log(data);
            $scope.podSeqList = data.podSeqList;

        });
    };

    $scope.userId ='';
    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    // handson
    function handson(data) {
        console.log("handson data");
        function negativeValueRenderer(instance, td, row, col, prop, value, cellProperties) {
            Handsontable.renderers.TextRenderer.apply(this, arguments);
            td.style.background = 'gray';
            td.style.fontStyle = 'italic';
            td.style.color = 'black';
        }
        var transData = [];
        var NoOfReportDetails = [];

        transData = data;

        var globalHeaders = [ 'Select', 'Ex-Voyage','Rotation', 'POL', 'POT1', 'POT2', 'POT3', 'POT4', 'FPOD', 'MLO', 'SUB SLOT', 'STACK', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG2', '00G4', 'R120', 'R140', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'MI20', 'MI40', 'FLEXI20', 'FLEXI40', 'IM5120', 'IM5140', 'SPECIAL', 'TOTAL_TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE TO', 'IM CHARGE', 'SHIPMENT','BILLING TERMS' ];
        var readtest = true;
        var user ='E046,E367,E764,E1068,E1070,E1163';
        if(user.indexOf($scope.userId)== -1){
            readtest = true;
        }
        else{
            readtest = false;
        }
        var globalColumns = [ {
            data : 'select',
            type : 'checkbox'
        }, {
            data : 'exvoyageNo',

        }, {
            data : 'rotationno',

        }, {
            data : 'pol',

        }, {
            data : 'pot1',

        }, {
            data : 'pot2',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'pot3',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'pot4',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'fpod',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'mloshort',

        }, {
            data : 'subslot',
            type : 'autocomplete',
            source : angular.copy($scope.subslotList),
        }, {
            data : 'stack',
            type : 'autocomplete',
            source : angular.copy($scope.stackList),
            //readOnly: true,
            readonly : readtest,
        }, {
            data : 'm20',
            type : 'numeric'
        }, {
            data : 'm40',
            type : 'numeric'
        }, {
            data : 'm45',
            type : 'numeric'
        }, {
            data : 'd20',
            type : 'numeric'
        }, {
            data : 'd40',
            type : 'numeric'
        }, {
            data : 'd45',
            type : 'numeric'
        }, {
            data : 'r20',
            type : 'numeric'
        }, {
            data : 'r40',
            type : 'numeric'
        }, {
            data : 'oog20',
            type : 'numeric'
        }, {
            data : 'oog40',
            type : 'numeric'
        }, {
            data : 'ri20',
            type : 'numeric'
        }, {
            data : 'ri40',
            type : 'numeric'
        }, {
            data : 'mh40',
            type : 'numeric'
        }, {
            data : 'dh40',
            type : 'numeric'
        }, {
            data : 'rh40',
            type : 'numeric'
        }, {
            data : 'di20',
            type : 'numeric'
        }, {
            data : 'di40',
            type : 'numeric'
        }, {
            data : 'mi20',
            type : 'numeric'
        }, {
            data : 'mi40',
            type : 'numeric'
        }, {
            data : 'flexi20',
            type : 'numeric'
        }, {
            data : 'flexi40',
            type : 'numeric'
        }, {
            data : 'im5120',
            type : 'numeric'
        }, {
            data : 'im5140',
            type : 'numeric'
        }, {
            data : 'specialrate',
            type : 'autocomplete',
            source : [ "One-Off Rate",  "OVERWEIGHT UNITS", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
            "BREAKBULK","VESSEL SKIPPING","SPECIAL RATE","LPG TANKS","HELIUM TANKS" ,"CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS",
            "MIXED IMCO","REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           	"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           	"AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()

        }, {
            data : 'totalTues',
            type : 'numeric'
        }, {
            data : 'weight',
            type : 'numeric'
        }, {
            data : 'oogsl',
            type : 'numeric'
        }, {
            data : 'remarks'
        }, {
            data : 'wo',
            type : 'numeric'
        }, {
            data : 'invoiceTo',
            type : 'autocomplete',
            source : []
        }, {
            data : 'imCharge',
            type : 'autocomplete',
            source : [ "DIRECT", "IN-DIRECT" ]
        }, {
            data : 'shipment',
            type : 'autocomplete',
            source : [ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO" ]

        },{
            data : 'billingTerms',
            type : 'autocomplete',
            source : [  "SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR","WET BLUE SHIPMENTS", "MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls"].sort()

        }

        ]
        var container = document.getElementById('transLoadingHandson'), save = $('save'), transLoadingHandson;
        transLoadingHandson = new Handsontable(container, {
            data : transData,
            colHeaders : globalHeaders,
            columns : globalColumns,
            rowHeaders : true,
            cells : function(row, col, prop) {
                var cellProperties = {};
                if (prop == 'TOTAL_TUES') {
                    cellProperties.readOnly = true;
                } else {
                    cellProperties.readOnly = false;
                }

                var cellProperties = {};

                if (col == 1) {
                    cellProperties.readOnly = true;
                }
                if (col == 2) {
                    cellProperties.readOnly = true;
                }
                if (col == 3 || col == 4 || col == 5 || col == 6 || col == 7  || col == 8  || col == 9  || col == 10) {
                    cellProperties.readOnly = true;
                }
                
//                debugger
                if (col == 11  && ($scope.userId != 'M001' && $scope.userId != 'E046'  && $scope.userId != 'E367' &&  $scope.userId != 'E764'  && $scope.userId != 'E1068' && $scope.userId != 'E1070' && $scope.userId != 'E1163')) {
               		cellProperties.readOnly = true;
                }
                

                if (col == 8) {
                    cellProperties.readOnly = true;
                }

                angular.forEach(transData, function(bean, idx) {
                    if (bean.flag12 == 0 && bean.flag23 != 0 && (col == 4 || col == 8) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 == 0 && bean.flag23 == 0 && (col == 4 || col == 5) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 == 0 && bean.flag34 != 0 && (col == 5 || col == 8) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 == 0 && bean.flag34 == 0 && (col == 5 || col == 6) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 != 0 && bean.flag34 == 0 && bean.flag4f != 0 && (col == 6 || col == 8) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 != 0 && bean.flag34 == 0 && bean.flag4f == 0 && (col == 6 || col == 7) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 != 0 && bean.flag34 != 0 && bean.flag4f == 0 && (col == 7 || col == 8) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    }
                });

                return cellProperties;
            },

            afterChange : function(change, source) {
                if (source === 'loadData') {

                    return;
                } else {

                    var rownum = change[0][0];
                    transLoadingHandson.loadData(transData);
                    var rlen = transLoadingHandson.countRows();
                    var mlo = '';
                    var a = 0;
                    var rlen = transLoadingHandson.countRows();
                    var colIndex = rownum;
                    if (change[0][1] == 'dh40') {

                        var D40 = transLoadingHandson.getDataAtRowProp(rownum, 'd40');
                        var D45 = transLoadingHandson.getDataAtRowProp(rownum, 'd45');
                        var DH40 = transLoadingHandson.getDataAtRowProp(rownum, 'dh40');
                        ;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rh40') {

                        var RH40 = transLoadingHandson.getDataAtRowProp(rownum, 'rh40');
                        var R4O = transLoadingHandson.getDataAtRowProp(rownum, 'r40');

                        if (RH40 > R4O) {

                            transLoadingHandson.setDataAtRowProp(rownum, 'rh40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'di20') {

                        var DI20 = transLoadingHandson.getDataAtRowProp(rownum, 'di20');
                        var D20 = transLoadingHandson.getDataAtRowProp(rownum, 'd20');
                        if (DI20 > D20) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'di20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'di40') {

                        var DI40 = transLoadingHandson.getDataAtRowProp(rownum, 'di40');
                        var D40 = transLoadingHandson.getDataAtRowProp(rownum, 'd40');
                        if (DI40 > D40) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'di40', 0);
                            logger.logError("DI40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'mi20') {

                        var MI20 = transLoadingHandson.getDataAtRowProp(rownum, 'mi20');
                        var M20 = transLoadingHandson.getDataAtRowProp(rownum, 'm20');
                        if (MI20 > M20) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'loadData');
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }

                    if (change[0][1] == 'mi40') {

                        var MI40 = transLoadingHandson.getDataAtRowProp(rownum, 'mi40');
                        var M40 = transLoadingHandson.getDataAtRowProp(rownum, 'm40');
                        if (MI40 > M40) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'loadData');
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'pot2') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        var pot1 = transLoadingHandson.getDataAtRowProp(rownum, 'pot1');
                        var pot3 = transLoadingHandson.getDataAtRowProp(rownum, 'pot3');

                        if (pot1 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT2 different. POT2 Should not be same as POT1");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot2', oldvalue, 'loadData');
                        }

                        if (pot3 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT2 different. POT2 Should not be same as POT1");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot2', oldvalue, 'loadData');
                        }

                        var portexist = $scope.hansonpol.indexOf(newValue);
                        if (portexist == -1) {
                            logger.logError(newValue + " POT2 port is wrong. Please select correct POT2");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot2', '', 'loadData');
                        }

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old POT2 " + oldvalue + " and new POT2 " + newValue + " Port Iso code is different.Not allowed to change port POT2 </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'pot2', oldvalue, 'loadData');
                                }

                            });

                        }

                    }

                    if (change[0][1] == 'pot3') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        var pot2 = transLoadingHandson.getDataAtRowProp(rownum, 'pot2');
                        var pot4 = transLoadingHandson.getDataAtRowProp(rownum, 'pot4');

                        if (pot2 == '' || pot2 == undefined || pot2 == null) {
                            logger.logError("Please add pot2 before selecting pot3");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', '', 'loadData');
                        }

                        if (pot2 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT3 different. POT3 Should not be same as POT2");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', oldvalue, 'loadData');
                        }

                        if (pot4 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT3 different. POT3 Should not be same as POT4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', oldvalue, 'loadData');
                        }

                        var portexist = $scope.hansonpol.indexOf(newValue);
                        if (portexist == -1) {
                            logger.logError(newValue + " POT3 port is wrong. Please select correct POT3");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', '', 'loadData');
                        }

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old POT3 " + oldvalue + " and new POT3 " + newValue + " Port Iso code is different.Not allowed to change port POT3 </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'pot3', oldvalue, 'loadData');
                                }

                            });

                        }

                    }
                    if (change[0][1] == 'pot4') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        var pot3 = transLoadingHandson.getDataAtRowProp(rownum, 'pot3');
                        var fpod = transLoadingHandson.getDataAtRowProp(rownum, 'fpod');
                        var pot2 = transLoadingHandson.getDataAtRowProp(rownum, 'pot2');

                        if (pot3 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT4 different. POT4 Should not be same as POT3");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', oldvalue, 'loadData');
                        }

                        if (fpod == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT4 different. POT4 Should not be same as FPOD");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', oldvalue, 'loadData');
                        }
                        if (pot2 == '' || pot2 == undefined || pot2 == null) {
                            logger.logError("Please add pot2 before selecting pot4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', '', 'loadData');
                        }

                        if (pot3 == '' || pot3 == undefined || pot3 == null) {
                            logger.logError("Please add pot3 before selecting pot4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', '', 'loadData');
                        }

                        var portexist = $scope.hansonpol.indexOf(newValue);
                        if (portexist == -1) {
                            logger.logError(newValue + " POT4 port is wrong. Please select correct POT4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', '', 'loadData');
                        }

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old POT4 " + oldvalue + "and new POT4 " + newValue + " Port Iso code is different.Not allowed to change port POT4 </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'pot4', oldvalue, 'loadData');
                                }

                            });

                        }

                    }

                    if (change[0][1] == 'fpod') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old FPOD " + oldvalue + " and new FPOD " + newValue + " Port Iso code is different.Not allowed to change port FPOD </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'fpod', oldvalue, 'loadData');
                                }

                            });

                        }

                    }

                    var objc = $scope.cureobj[rownum];
                    if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || change[0][1] == 'ri40' || change[0][1] == 'oogsl' || change[0][1] == 'flexi20' || change[0][1] == 'flexi40' || change[0][1] == 'im5120' || change[0][1] == 'im5140') {
                        if (objc[change[0][1]] < change[0][3]) {
                            logger.logError(" Enter value less than allocated " + change[0][1].toUpperCase());

                            transLoadingHandson.setDataAtRowProp(rownum, change[0][1], change[0][2], 'loadData');
                            return false;
                        }
                    }

                    if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || change[0][1] == 'oogsl' || change[0][1] == 'flexi20' || change[0][1] == 'flexi40' || change[0][1] == 'im5120' || change[0][1] == 'im5140') {

                        var M20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'm20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'm20');
                        var M40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'm40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'm40');
                        var M45 = (transLoadingHandson.getDataAtRowProp(colIndex, 'm45') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'm45');
                        var D20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'd20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'd20');
                        var D40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'd40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'd40');
                        var D45 = (transLoadingHandson.getDataAtRowProp(colIndex, 'd45') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'd45');
                        var R20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'r20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'r20');
                        var R40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'r40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'r40');
                        var OOG20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'oog20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'oog20');
                        var OOG40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'oog40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'oog40');
                        var RI20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'ri20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'ri20');
                        var RI40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'ri40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'ri40');
                        var oogsl = (transLoadingHandson.getDataAtRowProp(colIndex, 'oogsl') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'oogsl');
                        var flexi20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'flexi20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'flexi20');
                        var flexi40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'flexi40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'flexi40');
                        var im5120 = (transLoadingHandson.getDataAtRowProp(colIndex, 'im5120') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'im5120');
                        var im5140 = (transLoadingHandson.getDataAtRowProp(colIndex, 'im5140') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'im5140');

                        if (rownum == colIndex) {

                            a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(flexi20)) ? 0 : parseInt(flexi20)) + 2 * (isNaN(parseInt(flexi40)) ? 0 : parseInt(flexi40)) + 1 * (isNaN(parseInt(im5120)) ? 0 : parseInt(im5120)) + 2 * (isNaN(parseInt(im5140)) ? 0 : parseInt(im5140));
                            transLoadingHandson.setDataAtRowProp(rownum, 'totalTues', a, 'loadData')
                        }

                    }
                    $scope.calculationdata = transLoadingHandson.getData();
                }

            }

        });
        $scope.saveData = function(transhipmentLoadingForm) {
            console.log("inside save")
            $scope.assigntransLoading();
            /*
             * if (new
             * validationService().checkFormValidity($scope.transhipmentLoadingForm)) {
             *  } else { toaster.pop('error', "Please fill the required fields",
             * logger.getErrorHtmlNew($scope.transhipmentLoadingForm.$validationSummary),
             * 5500, 'trustedHtml'); }
             */
        };
        $scope.requestAllcation = function() {

            var isValid = true;
            var warningMsg = "";

            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '' || selectedList == undefined || selectedList.length == 0) {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }

            if (isValid) {
                $scope.transhipmentLoading.pol = $stateParams.pol;
                $scope.transhipmentLoading.pod = $stateParams.pod;

                if ($stateParams.pol.indexOf(",") != -1) {
                    pol = $stateParams.pol.split(",").join("','");

                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if (polseqlise != undefined && polseqlise.length > 0) {
                        $scope.transhipmentLoading.pol = polseqlise[0].pol;
                    }
                }

                var objWholeData = {
                    'transhipmentLoadingHeader' : $scope.transhipmentLoading,
                    'transhipmentLoading' : selectedList,

                };

                var myURL = 'app/transLoading/insertallocation';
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
                    logger.logSuccess("Your request for allocation has been sent to Customer Service !");

                    if (data.loadingIds == '' || data.loadingIds == undefined || data.loadingIds == null || data.loadingIds == 'null') {
                        $state.go('app.operations.loading.transhipmentLoading');
                    } else {
                        sharedProperties.setObject(data.loadingIds);

                        $state.go('app.operations.loading.transReqLoading-container');
                    }

                }).error(function(data) {

                });

            } else {
                logger.logError("\n" + warningMsg);
                isValid = true;
            }
        }
        $scope.updatechange = function() {

            var isValid = true;
            var warningMsg = "";

            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '') {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }

            if (isValid) {

                $scope.transhipmentLoading.pol = $stateParams.pol;
                $scope.transhipmentLoading.pod = $stateParams.pod;

                if ($stateParams.pol.indexOf(",") != -1) {
                    pol = $stateParams.pol.split(",").join("','");

                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if (polseqlise != undefined && polseqlise.length > 0) {
                        $scope.transhipmentLoading.pol = polseqlise[0].pol;
                    }

                }

                if (isValid) {
                    var objWholeData = {
                        'transhipmentLoadingHeader' : $scope.transhipmentLoading,
                        'transhipmentLoading' : selectedList,

                    };
                    console.log(objWholeData);

                    var myURL = 'app/transLoading/updatetranshipment';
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

                        if (data.success == true) {
                            logger.logSuccess("Data saved successfully!");
                            $state.go('app.operations.loading.transhipmentLoading');
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {

                    });
                } else {
                    logger.logError("\n" + warningMsg);
                    isValid = true;
                }
            } else {
                logger.logError("\n" + warningMsg);
                isValid = true;
            }

        }

        $scope.assigntransLoading = function() {
            var isValid = true;
            var warningMsg = "";
            $('#assignvoyage').attr('disabled', true);
            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '') {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            } else {
                angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                    if (bean.flsApprove == 'N' && bean.select == true) {
                        var rowidx = idx + 1;
                      //  warningMsg += "<li>Row  " + rowidx + ": FLS Not approved for previous loading</li>";
                     //   isValid = false;
                    }
                    if (bean.caStatus == 'Y' && bean.select == true) {
                        var rowidx = idx + 1;
                        warningMsg += "<li>Row  " + rowidx + ": CA Request Exists! Unable to Assign</li>";
                        isValid = false;
                    }
                    
                });

                if ($stateParams.pol.indexOf(",") != -1) {
                    pol = $stateParams.pol.split(",").join("','");

                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if (polseqlise != undefined && polseqlise.length > 0) {
                        pol = polseqlise[0].pol;
                    }

                }

                angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                    if (pol == 'AEJE1' || pol == 'AEJE2' || pol == 'AEJE3') {
                        var rowidx = idx + 1;
                        if (bean.select == true && (bean.stack == '' || bean.stack == null || bean.stack == undefined)) {
                            warningMsg += "<li>Row  " + rowidx + ":Please   select stack! </li>";
                            isValid = false;
                        } else if (bean.select == true && bean.stack.indexOf(",")==-1 && $scope.stackList.indexOf(bean.stack) == -1) {

                            warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " Stack is wrong. please select correct stack ! </li>";
                            isValid = false;

                        }else if (bean.select == true && bean.stack.indexOf(",")>-1) {
                            var splt = bean.stack.split(',')
                            for(var i =0;i<splt.length;i++){
                                if($scope.stackList.indexOf(splt[i]) == -1){
                                    warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " Stack is wrong. please select correct stack ! </li>";        
                                    isValid = false;
                                    break;
                                }
                            }
                        }
                    }

                });

                angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                    var rowidx = idx + 1;

                    if (bean.subslot != undefined && bean.subslot != "" && bean.subslot != null && bean.subslot != "null" && bean.select == true && $scope.subslotList.indexOf(bean.subslot) == -1) {
                        warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " SubSlot is wrong. please select correct SubSlot ! </li>";
                        isValid = false;

                    }
                    if ((bean.weight == undefined || bean.weight == "" || bean.weight == null || bean.weight == 0) && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please add weight ! </li>";
                        isValid = false;

                    }
                    if ((bean.flexi20 > 0 || bean.flexi40 > 0) && (bean.specialrate == null || bean.specialrate == "" || bean.specialrate == undefined) && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please select Special type as FLEXI ! </li>";
                        isValid = false;

                    }
                    if (((bean.flexi20 == null || bean.flexi20 == "" || bean.flexi20 == undefined || bean.flexi20 == 0) && (bean.flexi40 == null || bean.flexi40 == "" || bean.flexi40 == undefined || bean.flexi40 == 0)) && (bean.specialrate != null && bean.specialrate != "" && bean.specialrate != undefined) && bean.specialrate.includes("FLEXI") && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please provide Flexi containers ! </li>";
                        isValid = false;
                    }
                    if ((bean.d20 == undefined || bean.d20 == "" || bean.d20 == null || bean.d20 == 0) && (bean.di20>bean.d20 || bean.di20>0) && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please enter D20 ! </li>";
                        isValid = false;
                    }
                    if ((bean.d40 == undefined || bean.d40 == "" || bean.d40 == null || bean.d40 == 0) && (bean.dh40>0 || bean.di40>0 || bean.dh40>bean.d40 || bean.di40>bean.d40 ) && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please enter D40 ! </li>";
                        isValid = false;
                    }
                });

            }

            if (isValid) {

                if ($scope.transhipmentLoading.voyageId == 'ITT') {
                    $scope.transhipmentLoading.pol = $scope.transhipmentLoading.polSequence;
                    $scope.transhipmentLoading.pod = $scope.transhipmentLoading.podSequence;

                    if (isValid) {

                        $scope.transhipmentLoading.polSequence = 0;
                        $scope.transhipmentLoading.podSequence = 0;
                    }

                } else {
                    $scope.transhipmentLoading.pol = $stateParams.pol;
                    $scope.transhipmentLoading.pod = $stateParams.pod;

                    if ($stateParams.pol.indexOf(",") != -1) {
                        pol = $stateParams.pol.split(",").join("','");

                        var polseqlise = $filter('filter')($scope.polSeqList, {
                            id : $scope.transhipmentLoading.polSequence
                        });
                        if (polseqlise != undefined && polseqlise.length > 0) {
                            $scope.transhipmentLoading.pol = polseqlise[0].pol;
                        }
                    }

                    if (Number($scope.transhipmentLoading.polSequence) >= Number($scope.transhipmentLoading.podSequence)) {
                        warningMsg += "<li> Please select pod sequence should be greater then pol sequence  </li>";
                        isValid = false;
                    }
                }

                /**/

                if (isValid) {
                    var objWholeData = {
                        'transhipmentLoadingHeader' : $scope.transhipmentLoading,
                        'transhipmentLoading' : selectedList,

                    };
                    console.log("objWholeData");
                    console.log(objWholeData);

                    var myURL = 'app/transLoading/insert';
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

                        if (data.success == true) {
                            $('#assignvoyage').attr('disabled', false);
                            logger.logSuccess("Vessel and Voyage are assigned successfully !");
                            if (data.loadingIds == '' || data.loadingIds == undefined || data.loadingIds == null || data.loadingIds == 'null') {
                                $location.path("/home/dashboard")
                            } else {
                                sharedProperties.setObject(data.loadingIds);
                                // logger.logSuccess("Vessel and Voyage are
                                // assigned successfully !");
                                $state.go('app.operations.loading.transhipmentLoading-container');
                            }
                        } else {
                            $('#assignvoyage').attr('disabled', false);
                            logger.logError(data.message);
                        }

                    }).error(function(data) {

                    });
                } else {
                    $('#assignvoyage').attr('disabled', false);
                    logger.logError("\n" + warningMsg);
                    isValid = true;
                }
            } else {
                $('#assignvoyage').attr('disabled', false);
                logger.logError("\n" + warningMsg);
                isValid = true;
            }

        }

        $scope.cancel = function() {
            // $state.go('app.operations.loading.transhipmentLoading');

            $location.path("/home/dashboard")
        };

        // assign

        /*
         * if (new
         * validationService().checkFormValidity($scope.transhipmentLoadingForm)) {
         *  } else { toaster.pop('error', "Please fill the required fields",
         * logger.getErrorHtmlNew($scope.transhipmentLoadingForm.$validationSummary),
         * 5500, 'trustedHtml'); }
         */

        $scope.getminvessel = function() {
            $('#assignvoyage').attr('disabled', true);
            if (new validationService().checkFormValidity($scope.transhipmentLoadingForm)) {

                var isValid = true;
                var warningMsg = "";

                var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                    select : true
                });
                if (selectedList == '' || selectedList == undefined || selectedList.length == 0) {
                    warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                    isValid = false;
                }
                var sameBooking=false;
                for(var i=0;i<selectedList.length;i++){
                    for(var j=0;j<selectedList.length;j++){
                        if(i!=j){
                       
                        if(selectedList[i].pol==selectedList[j].pol && selectedList[i].pot1==selectedList[j].pot1
                                && selectedList[i].pot2==selectedList[j].pot2
                                &&  selectedList[i].mlo==selectedList[j].mlo &&  selectedList[i].fpod==selectedList[j].fpod  
                                && selectedList[i].stack==selectedList[j].stack && selectedList[i].transhipvoyage==selectedList[j].transhipvoyage
                                && selectedList[i].transDetailId==selectedList[j].transDetailId ){
                            sameBooking=true;
                        }
                        
                        }
                    }
                }
               
                if(sameBooking){
                    warningMsg += "<li>Booking are duplicated .Please Select  Only One Transhipment to Assigning </li>";
                    isValid = false;
                    $('#assignvoyage').attr('disabled', false);
                }
                if(isValid){
                    var objWholeData = {
                            'vesselListMin' : $scope.vesselList,
                            'vesselId' : $scope.transhipmentLoading.vesselId,
                            'transhipmentLoading' : selectedList,
                            'fromPol' : pol

                        };
                        console.log("objWholeData")
                        console.log(objWholeData)
                        var getminvessel = 'app/transLoading/getminvessel';
                        $http.post(getminvessel, objWholeData).success(function(result) {
                            console.log("result of min vessel")
                            console.log(result)
                              $('#assignvoyage').attr('disabled', false);
                            if (result.minvaue == 0) {
//                                debugger;
                                $scope.view = "The nearest vessel - " +result.minVessel + ",voyage - " + result.minVoyage + 
                                "and Etd - " + result.minEtd + " .Do u want to select vessel Again ? "
                                ngDialog.openConfirm({template : 'minvesselselect' ,  preCloseCallback : 'preCloseCallbackOnScope',
                                    scope : $scope}).then(function() {
                                    $scope.saveData(transhipmentLoadingForm);
                                });
                            } 
                            else
                                {
                                $scope.view = "The nearest vessel has been selected .Do you want to select vessel again ? "
                                ngDialog.openConfirm({template : 'minvesselselect' ,  preCloseCallback : 'preCloseCallbackOnScope',
                                    scope : $scope}).then(function() {
                                    $scope.saveData(transhipmentLoadingForm);
                                });
                            
                                }
                        });
                }else {
                    logger.logError("\n" + warningMsg);
                    isValid = true;
                    $('#assignvoyage').attr('disabled', false);
                }
                
                
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transhipmentLoadingForm.$validationSummary), 5500, 'trustedHtml');
                $('#assignvoyage').attr('disabled', false);
            }
            
        };

        // assign

    }
    ;

});

app.controller('transLoadingViewCtrl', function($scope, $rootScope, validationService, sharedProperties, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    $scope.transLoadingList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.isAssign = false;
    $scope.transhipmentLoading = {

        vesselId : '',
        voyageId : '',
        polSequence : '',
        podSequence : '',
        pol : '',
        pod : '',
        eta : '',
        etd : ''
    };

    var pol = $stateParams.pol;
    var pod = $stateParams.pod;
    var fpod = $stateParams.fpod;

    $scope.multipol = false;
    $scope.transhipmentLoading.pot = $stateParams.pol;
    if ($stateParams.pol.indexOf(",") != -1) {
        pol = $stateParams.pol.split(",").join("','");
        $scope.multipol = true;
    }

    $scope.transhipmentLoading.fpod = $stateParams.pod;
    $scope.transhipmentLoading.finalpod = $stateParams.fpod;
    var exvoyage = $stateParams.exvoyage;
    var obj = {
        pol : pol,
        pod : pod,
        fpod : fpod,
        exvoyage : exvoyage
    }
    $scope.cureobj = [];
    $scope.stackList = [];
    $scope.hansonpol = [];
    $scope.subslotList = [];

    $http.get('booking/request/subslot').success(function(subdatas) {
        var subslot = subdatas.subSlotList;

        angular.forEach(subslot, function(value, key) {
            $scope.subslotList.push(value.slotShortName);

        });

        $http.get('booking/request/stack').success(function(stackdatas) {

            angular.forEach(stackdatas, function(value, key) {
                $scope.stackList.push(value.stackCode);

            });
            $http.post('transbooking/request/fpod').success(function(datas) {
                $scope.polList = datas.fpodList;

                angular.forEach(datas.fpodList, function(value, key) {
                    $scope.hansonpol.push(value.id);

                });

                $scope.calculationdata = [];
                $http.post('app/transLoading/getSplitingData', obj).success(function(data) {
                    if (data.success == true) {

                        data.transhipmentLoading.sort(function(a, b) {
                            var nameA = a.exvoyageNo.toLowerCase(), nameB = b.exvoyageNo.toLowerCase();
                            var nameAM = a.exvoyageNo.toLowerCase(), nameBM = b.exvoyageNo.toLowerCase()
                            if (nameA < nameB) {
                                return -1
                            } // sort string ascending

                            if (nameA > nameB)
                                return 1
                            return 0 // default return value (no sorting)
                        })

                        $scope.cureobj = data.transhipmentLoading;
                        handson(angular.copy(data.transhipmentLoading));
                        $scope.calculationdata = data.transhipmentLoading;
                    } else {
                        logger.logError(data.message);
                        $state.go('app.operations.loading.transhipmentLoading');
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {

            });
        }).error(function(data) {

        });
    }).error(function(data) {

    });

    $http.get('app/transLoading/vessel?pol=' + pol + '&pod=' + pod + '').success(function(data) {
        $scope.vesselList = data.vesselList;
    });

    $scope.$watch('transhipmentLoading.vesselId', function(newValue, oldValue) {
        $scope.transhipmentLoading.voyageId = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.transhipmentLoading.vesselId, pol, pod);
        }
    });

    // Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId, pol, pod) {
        $http.get('app/transLoading/voyage?vessel=' + vesselId + '&pol=' + pol + '&pod=' + pod + '').success(function(data) {

            $scope.voyageList = data.voyageList;
            console.log("data.voyageList")
            console.log(data.voyageList)

        });
    };

    $scope.$watch('transhipmentLoading.voyageId', function(newValue, oldValue) {
        $scope.transhipmentLoading.polSeq = '';
        $scope.transhipmentLoading.podSeq = '';
        $scope.polSeqList = [];
        $scope.podSeqList = [];
        if (newValue != '') {
            $scope.getpolSeqValues($scope.transhipmentLoading.voyageId, pol);
            $scope.getpodSeqValues($scope.transhipmentLoading.voyageId, pod);
        }
    });

    $scope.getpolSeqValues = function(voyageId, pol) {
        $http.get('app/transLoading/getPolSeq?voyageId=' + voyageId + '&pol=' + pol + '').success(function(data) {
            console.log("data-pol values");
            console.log(data);
            $scope.polSeqList = data.polSeqList;

        });
    };
    $scope.getpodSeqValues = function(voyageId, pod) {

        $http.get('app/transLoading/getPodSeq?voyageId=' + voyageId + '&pod=' + pod + '').success(function(data) {

            console.log("data-pod values");
            console.log(data);
            $scope.podSeqList = data.podSeqList;

        });
    };

    $scope.userId ='';
    $http.post('app/dashboard/getUserObj').success(function(datas){
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    // handson
    function handson(data) {
        console.log("handson data");
        function negativeValueRenderer(instance, td, row, col, prop, value, cellProperties) {
            Handsontable.renderers.TextRenderer.apply(this, arguments);
            td.style.background = 'gray';
            td.style.fontStyle = 'italic';
            td.style.color = 'black';
        }
        var transData = [];
        var NoOfReportDetails = [];
        var readtest = true;
        var user ='E046,E367,E764,E1068,E1070,E1163';
        if(user.indexOf($scope.userId)== -1){
            readtest = true;
        }
        else{
            readtest = false;
        }
        transData = data;

        var globalHeaders = [ 'Select', 'Ex-Voyage', 'POL', 'POT1', 'POT2', 'POT3', 'POT4', 'FPOD', 'MLO', 'SUB SLOT', 'STACK', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG2', '00G4', 'R120', 'R140', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'MI20', 'MI40', 'FLEXI20', 'FLEXI40', 'IM5120', 'IM5140', 'SPECIAL', 'TOTAL_TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE TO', 'IM CHARGE', 'SHIPMENT','BILLING TERMS' ];

        var globalColumns = [ {
            data : 'select',
            type : 'checkbox'
        }, {
            data : 'exvoyageNo',

        }, {
            data : 'pol',

        }, {
            data : 'pot1',

        }, {
            data : 'pot2',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'pot3',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'pot4',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'fpod',
            type : 'autocomplete',
            source : angular.copy($scope.hansonpol),
        }, {
            data : 'mloshort',

        }, {
            data : 'subslot',
            type : 'autocomplete',
            source : angular.copy($scope.subslotList),
        }, {
            data : 'stack',
            type : 'autocomplete',
            source : angular.copy($scope.stackList),
            //readOnly: true,
           readonly : readtest,
        }, {
            data : 'm20',
            type : 'numeric'
        }, {
            data : 'm40',
            type : 'numeric'
        }, {
            data : 'm45',
            type : 'numeric'
        }, {
            data : 'd20',
            type : 'numeric'
        }, {
            data : 'd40',
            type : 'numeric'
        }, {
            data : 'd45',
            type : 'numeric'
        }, {
            data : 'r20',
            type : 'numeric'
        }, {
            data : 'r40',
            type : 'numeric'
        }, {
            data : 'oog20',
            type : 'numeric'
        }, {
            data : 'oog40',
            type : 'numeric'
        }, {
            data : 'ri20',
            type : 'numeric'
        }, {
            data : 'ri40',
            type : 'numeric'
        }, {
            data : 'mh40',
            type : 'numeric'
        }, {
            data : 'dh40',
            type : 'numeric'
        }, {
            data : 'rh40',
            type : 'numeric'
        }, {
            data : 'di20',
            type : 'numeric'
        }, {
            data : 'di40',
            type : 'numeric'
        }, {
            data : 'mi20',
            type : 'numeric'
        }, {
            data : 'mi40',
            type : 'numeric'
        }, {
            data : 'flexi20',
            type : 'numeric'
        }, {
            data : 'flexi40',
            type : 'numeric'
        }, {
            data : 'im5120',
            type : 'numeric'
        }, {
            data : 'im5140',
            type : 'numeric'
        }, {
            data : 'specialrate',
            type : 'autocomplete',
            source : [ "One-Off Rate",  "OVERWEIGHT UNITS", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
            "BREAKBULK" ,"VESSEL SKIPPING","SPECIAL RATE","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS","MIXED IMCO"
            ,"REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           	"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           	"AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()

        }, {
            data : 'totalTues',
            type : 'numeric'
        }, {
            data : 'weight',
            type : 'numeric'
        }, {
            data : 'oogsl',
            type : 'numeric'
        }, {
            data : 'remarks'
        }, {
            data : 'wo',
            type : 'numeric'
        }, {
            data : 'invoiceTo',
            type : 'autocomplete',
            source : []
        }, {
            data : 'imCharge',
            type : 'autocomplete',
            source : [ "DIRECT", "IN-DIRECT" ]
        }, {
            data : 'shipment',
            type : 'autocomplete',
            source : [ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO" ]

        }, {
            data : 'billingTerms',
            type : 'autocomplete',
            source : [  "SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR","WET BLUE SHIPMENTS", "MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls"].sort()

        },

        ]
        var container = document.getElementById('transLoadingHandson'), save = $('save'), transLoadingHandson;
        transLoadingHandson = new Handsontable(container, {
            data : transData,
            colHeaders : globalHeaders,
            columns : globalColumns,
            rowHeaders : true,
            cells : function(row, col, prop) {
                var cellProperties = {};
                if (prop == 'TOTAL_TUES') {
                    cellProperties.readOnly = true;
                } else {
                    cellProperties.readOnly = false;
                }

                var cellProperties = {};

                if (col == 1) {
                    cellProperties.readOnly = true;
                }
                if (col == 2) {
                    cellProperties.readOnly = true;
                }
                if (col == 3 || col == 4 || col == 5 || col == 6 || col == 7 || col == 9  ) {
                    cellProperties.readOnly = true;
                }
                
//                debugger
                if (col == 10  && ($scope.userId != 'M001' && $scope.userId != 'E046'  && $scope.userId != 'E367' &&  $scope.userId != 'E764'  && $scope.userId != 'E1068' && $scope.userId != 'E1070' && $scope.userId != 'E1163')) {
               		cellProperties.readOnly = true;
                }
                
                if (col == 8) {
                    cellProperties.readOnly = true;
                }

                angular.forEach(transData, function(bean, idx) {
                    if (bean.flag12 == 0 && bean.flag23 != 0 && (col == 3 || col == 7) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 == 0 && bean.flag23 == 0 && (col == 3 || col == 4) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 == 0 && bean.flag34 != 0 && (col == 4 || col == 7) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 == 0 && bean.flag34 == 0 && (col == 4 || col == 5) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 != 0 && bean.flag34 == 0 && bean.flag4f != 0 && (col == 5 || col == 7) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 != 0 && bean.flag34 == 0 && bean.flag4f == 0 && (col == 5 || col == 6) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    } else if (bean.flag12 != 0 && bean.flag23 != 0 && bean.flag34 != 0 && bean.flag4f == 0 && (col == 6 || col == 7) && row == idx) {

                        cellProperties.renderer = negativeValueRenderer;

                    }
                });

                return cellProperties;
            },

            afterChange : function(change, source) {
                if (source === 'loadData') {

                    return;
                } else {

                    var rownum = change[0][0];
                    transLoadingHandson.loadData(transData);
                    var rlen = transLoadingHandson.countRows();
                    var mlo = '';
                    var a = 0;
                    var rlen = transLoadingHandson.countRows();
                    var colIndex = rownum;
                    if (change[0][1] == 'dh40') {

                        var D40 = transLoadingHandson.getDataAtRowProp(rownum, 'd40');
                        var D45 = transLoadingHandson.getDataAtRowProp(rownum, 'd45');
                        var DH40 = transLoadingHandson.getDataAtRowProp(rownum, 'dh40');
                        ;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rh40') {

                        var RH40 = transLoadingHandson.getDataAtRowProp(rownum, 'rh40');
                        var R4O = transLoadingHandson.getDataAtRowProp(rownum, 'r40');

                        if (RH40 > R4O) {

                            transLoadingHandson.setDataAtRowProp(rownum, 'rh40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'di20') {

                        var DI20 = transLoadingHandson.getDataAtRowProp(rownum, 'di20');
                        var D20 = transLoadingHandson.getDataAtRowProp(rownum, 'd20');
                        if (DI20 > D20) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'di20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'di40') {

                        var DI40 = transLoadingHandson.getDataAtRowProp(rownum, 'di40');
                        var D40 = transLoadingHandson.getDataAtRowProp(rownum, 'd40');
                        if (DI40 > D40) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'di40', 0);
                            logger.logError("DI40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'mi20') {

                        var MI20 = transLoadingHandson.getDataAtRowProp(rownum, 'mi20');
                        var M20 = transLoadingHandson.getDataAtRowProp(rownum, 'm20');
                        if (MI20 > M20) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'loadData');
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }

                    if (change[0][1] == 'mi40') {

                        var MI40 = transLoadingHandson.getDataAtRowProp(rownum, 'mi40');
                        var M40 = transLoadingHandson.getDataAtRowProp(rownum, 'm40');
                        if (MI40 > M40) {
                            transLoadingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'loadData');
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'pot2') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        var pot1 = transLoadingHandson.getDataAtRowProp(rownum, 'pot1');
                        var pot3 = transLoadingHandson.getDataAtRowProp(rownum, 'pot3');

                        if (pot1 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT2 different. POT2 Should not be same as POT1");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot2', oldvalue, 'loadData');
                        }

                        if (pot3 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT2 different. POT2 Should not be same as POT1");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot2', oldvalue, 'loadData');
                        }

                        var portexist = $scope.hansonpol.indexOf(newValue);
                        if (portexist == -1) {
                            logger.logError(newValue + " POT2 port is wrong. Please select correct POT2");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot2', '', 'loadData');
                        }

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old POT2 " + oldvalue + " and new POT2 " + newValue + " Port Iso code is different.Not allowed to change port POT2 </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'pot2', oldvalue, 'loadData');
                                }

                            });

                        }

                    }

                    if (change[0][1] == 'pot3') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        var pot2 = transLoadingHandson.getDataAtRowProp(rownum, 'pot2');
                        var pot4 = transLoadingHandson.getDataAtRowProp(rownum, 'pot4');

                        if (pot2 == '' || pot2 == undefined || pot2 == null) {
                            logger.logError("Please add pot2 before selecting pot3");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', '', 'loadData');
                        }

                        if (pot2 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT3 different. POT3 Should not be same as POT2");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', oldvalue, 'loadData');
                        }

                        if (pot4 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT3 different. POT3 Should not be same as POT4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', oldvalue, 'loadData');
                        }

                        var portexist = $scope.hansonpol.indexOf(newValue);
                        if (portexist == -1) {
                            logger.logError(newValue + " POT3 port is wrong. Please select correct POT3");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot3', '', 'loadData');
                        }

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old POT3 " + oldvalue + " and new POT3 " + newValue + " Port Iso code is different.Not allowed to change port POT3 </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'pot3', oldvalue, 'loadData');
                                }

                            });

                        }

                    }
                    if (change[0][1] == 'pot4') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        var pot3 = transLoadingHandson.getDataAtRowProp(rownum, 'pot3');
                        var fpod = transLoadingHandson.getDataAtRowProp(rownum, 'fpod');
                        var pot2 = transLoadingHandson.getDataAtRowProp(rownum, 'pot2');

                        if (pot3 == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT4 different. POT4 Should not be same as POT3");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', oldvalue, 'loadData');
                        }

                        if (fpod == newValue && newValue != '' && newValue != undefined && newValue != null) {
                            logger.logError("Please select POT4 different. POT4 Should not be same as FPOD");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', oldvalue, 'loadData');
                        }
                        if (pot2 == '' || pot2 == undefined || pot2 == null) {
                            logger.logError("Please add pot2 before selecting pot4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', '', 'loadData');
                        }

                        if (pot3 == '' || pot3 == undefined || pot3 == null) {
                            logger.logError("Please add pot3 before selecting pot4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', '', 'loadData');
                        }

                        var portexist = $scope.hansonpol.indexOf(newValue);
                        if (portexist == -1) {
                            logger.logError(newValue + " POT4 port is wrong. Please select correct POT4");
                            transLoadingHandson.setDataAtRowProp(rownum, 'pot4', '', 'loadData');
                        }

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old POT4 " + oldvalue + "and new POT4 " + newValue + " Port Iso code is different.Not allowed to change port POT4 </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'pot4', oldvalue, 'loadData');
                                }

                            });

                        }

                    }

                    if (change[0][1] == 'fpod') {

                        var oldvalue = change[0][2];
                        var newValue = change[0][3];
                        var rownumpot = change[0][1];

                        if (oldvalue != '' && oldvalue != undefined && oldvalue != null) {
                            $scope.portIsonCode = [];
                            $http.get('app/transLoading/samePort?port=' + oldvalue + '').success(function(data) {
                                $scope.portIsonCode = data.podSeqList;
                                var isInvaild = false;
                                angular.forEach($scope.portIsonCode, function(bean, idx) {
                                    if (bean.id == newValue) {
                                        isInvaild = true;

                                    }
                                });

                                if (!isInvaild) {
                                    var warningMsg = "<li>  Old FPOD " + oldvalue + " and new FPOD " + newValue + " Port Iso code is different.Not allowed to change port FPOD </li>";
                                    logger.logError(warningMsg);
                                    transLoadingHandson.setDataAtRowProp(rownum, 'fpod', oldvalue, 'loadData');
                                }

                            });

                        }

                    }

                    var objc = $scope.cureobj[rownum];
                    if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || change[0][1] == 'ri40' || change[0][1] == 'oogsl' || change[0][1] == 'flexi20' || change[0][1] == 'flexi40' || change[0][1] == 'im5120' || change[0][1] == 'im5140') {
                        if (objc[change[0][1]] < change[0][3]) {
                            logger.logError(" Enter value less than allocated " + change[0][1].toUpperCase());

                            transLoadingHandson.setDataAtRowProp(rownum, change[0][1], change[0][2], 'loadData');
                            return false;
                        }
                    }

                    if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || change[0][1] == 'oogsl' || change[0][1] == 'flexi20' || change[0][1] == 'flexi40' || change[0][1] == 'im5120' || change[0][1] == 'im5140') {

                        var M20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'm20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'm20');
                        var M40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'm40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'm40');
                        var M45 = (transLoadingHandson.getDataAtRowProp(colIndex, 'm45') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'm45');
                        var D20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'd20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'd20');
                        var D40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'd40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'd40');
                        var D45 = (transLoadingHandson.getDataAtRowProp(colIndex, 'd45') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'd45');
                        var R20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'r20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'r20');
                        var R40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'r40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'r40');
                        var OOG20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'oog20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'oog20');
                        var OOG40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'oog40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'oog40');
                        var RI20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'ri20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'ri20');
                        var RI40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'ri40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'ri40');
                        var oogsl = (transLoadingHandson.getDataAtRowProp(colIndex, 'oogsl') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'oogsl');
                        var flexi20 = (transLoadingHandson.getDataAtRowProp(colIndex, 'flexi20') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'flexi20');
                        var flexi40 = (transLoadingHandson.getDataAtRowProp(colIndex, 'flexi40') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'flexi40');
                        var im5120 = (transLoadingHandson.getDataAtRowProp(colIndex, 'im5120') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'im5120');
                        var im5140 = (transLoadingHandson.getDataAtRowProp(colIndex, 'im5140') == null) ? 0 : transLoadingHandson.getDataAtRowProp(colIndex, 'im5140');

                        if (rownum == colIndex) {

                            a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(flexi20)) ? 0 : parseInt(flexi20)) + 2 * (isNaN(parseInt(flexi40)) ? 0 : parseInt(flexi40)) + 1 * (isNaN(parseInt(im5120)) ? 0 : parseInt(im5120)) + 2 * (isNaN(parseInt(im5140)) ? 0 : parseInt(im5140));
                            transLoadingHandson.setDataAtRowProp(rownum, 'totalTues', a, 'loadData')
                        }

                        $scope.calculationdata = transLoadingHandson.getData();

                    }
                }

            }

        });
        $scope.saveData = function(transhipmentLoadingForm) {
            if($scope.isAssign==false){
                $scope.isAssign=true;
                if (new validationService().checkFormValidity($scope.transhipmentLoadingForm)) {
                    $scope.assigntransLoading();
                } else {
                    toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transhipmentLoadingForm.$validationSummary), 5500, 'trustedHtml');
                }
                $scope.isAssign=false;
            }else{
                logger.logError("Already assign in progress! Please wait");    
            }
           
        };
        $scope.requestAllcation = function() {

            var isValid = true;
            var warningMsg = "";

            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '' || selectedList == undefined || selectedList.length == 0) {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }

            if (isValid) {
                $scope.transhipmentLoading.pol = $stateParams.pol;
                $scope.transhipmentLoading.pod = $stateParams.pod;

                if ($stateParams.pol.indexOf(",") != -1) {
                    pol = $stateParams.pol.split(",").join("','");

                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if (polseqlise != undefined && polseqlise.length > 0) {
                        $scope.transhipmentLoading.pol = polseqlise[0].pol;
                    }
                }

                var objWholeData = {
                    'transhipmentLoadingHeader' : $scope.transhipmentLoading,
                    'transhipmentLoading' : selectedList,

                };

                var myURL = 'app/transLoading/insertallocation';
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
                    logger.logSuccess("Your request for allocation has been sent to Customer Service !");

                    if (data.loadingIds == '' || data.loadingIds == undefined || data.loadingIds == null || data.loadingIds == 'null') {
                        $state.go('app.operations.loading.transhipmentLoading');
                    } else {
                        sharedProperties.setObject(data.loadingIds);

                        $state.go('app.operations.loading.transReqLoading-container');
                    }

                }).error(function(data) {

                });

            } else {
                logger.logError("\n" + warningMsg);
                isValid = true;
            }
        }
        $scope.updatechange = function() {

            var isValid = true;
            var warningMsg = "";

            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '') {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }

            if (isValid) {

                $scope.transhipmentLoading.pol = $stateParams.pol;
                $scope.transhipmentLoading.pod = $stateParams.pod;

                if ($stateParams.pol.indexOf(",") != -1) {
                    pol = $stateParams.pol.split(",").join("','");

                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if (polseqlise != undefined && polseqlise.length > 0) {
                        $scope.transhipmentLoading.pol = polseqlise[0].pol;
                    }

                }

                if (isValid) {
                    var objWholeData = {
                        'transhipmentLoadingHeader' : $scope.transhipmentLoading,
                        'transhipmentLoading' : selectedList,

                    };
                    console.log(objWholeData);

                    var myURL = 'app/transLoading/updatetranshipment';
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

                        if (data.success == true) {
                            logger.logSuccess("Data saved successfully!");
                            $state.go('app.operations.loading.transhipmentLoading');
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {

                    });
                } else {
                    logger.logError("\n" + warningMsg);
                    isValid = true;
                }
            } else {
                logger.logError("\n" + warningMsg);
                isValid = true;
            }

        }

        $scope.assigntransLoading = function() {
            var isValid = true;
            var warningMsg = "";
            $('#assignvoyage').attr('disabled', true);
            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '') {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            } else {
                angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                    if (bean.flsApprove == 'N' && bean.select == true) {
                        var rowidx = idx + 1;
                        warningMsg += "<li>Row  " + rowidx + ": FLS Not approved for previous loading</li>";
                        isValid = false;
                    }
                    if (bean.caStatus == 'Y' && bean.select == true) {
                        var rowidx = idx + 1;
                        warningMsg += "<li>Row  " + rowidx + ": CA Request Exists! Unable to Assign</li>";
                        isValid = false;
                    }
                });

                if ($stateParams.pol.indexOf(",") != -1) {
                    pol = $stateParams.pol.split(",").join("','");

                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if (polseqlise != undefined && polseqlise.length > 0) {
                        pol = polseqlise[0].pol;
                    }

                }

                angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                    if (pol == 'AEJE1' || pol == 'AEJE2' || pol == 'AEJE3') {
                        var rowidx = idx + 1;
                        if (bean.select == true && (bean.stack == '' || bean.stack == null || bean.stack == undefined)) {
                            warningMsg += "<li>Row  " + rowidx + ":Please   select stack! </li>";
                            isValid = false;
                        } else if (bean.select == true && bean.stack.indexOf(",")==-1 && $scope.stackList.indexOf(bean.stack) == -1) {

                            warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " Stack is wrong. please select correct stack ! </li>";
                            isValid = false;

                        }else if (bean.select == true && bean.stack.indexOf(",")>-1) {
                            var splt = bean.stack.split(',')
                            for(var i =0;i<splt.length;i++){
                                if($scope.stackList.indexOf(splt[i]) == -1){
                                    warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " Stack is wrong. please select correct stack ! </li>";        
                                    isValid = false;
                                    break;
                                }
                            }
                        }
                    }

                });

                angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                    var rowidx = idx + 1;

                    if (bean.subslot != undefined && bean.subslot != "" && bean.subslot != null && bean.subslot != "null" && bean.select == true && $scope.subslotList.indexOf(bean.subslot) == -1) {
                        warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " SubSlot is wrong. please select correct SubSlot ! </li>";
                        isValid = false;

                    }
                    if ((bean.weight == undefined || bean.weight == "" || bean.weight == null || bean.weight == 0) && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please add weight ! </li>";
                        isValid = false;

                    }
                    if ((bean.flexi20 > 0 || bean.flexi40 > 0) && (bean.specialrate == null || bean.specialrate == "" || bean.specialrate == undefined) && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please select Special type as FLEXI ! </li>";
                        isValid = false;

                    }
                    if (((bean.flexi20 == null || bean.flexi20 == "" || bean.flexi20 == undefined || bean.flexi20 == 0) && (bean.flexi40 == null || bean.flexi40 == "" || bean.flexi40 == undefined || bean.flexi40 == 0)) && (bean.specialrate != null && bean.specialrate != "" && bean.specialrate != undefined) && bean.specialrate.includes("FLEXI") && bean.select == true) {
                        warningMsg += "<li>Row  " + rowidx + ":  Please provide Flexi containers ! </li>";
                        isValid = false;
                    }

                });

            }

            if (isValid) {

                if ($scope.transhipmentLoading.voyageId == 'ITT') {
                    $scope.transhipmentLoading.pol = $scope.transhipmentLoading.polSequence;
                    $scope.transhipmentLoading.pod = $scope.transhipmentLoading.podSequence;

                    if (isValid) {

                        $scope.transhipmentLoading.polSequence = 0;
                        $scope.transhipmentLoading.podSequence = 0;
                    }

                } else {
                    $scope.transhipmentLoading.pol = $stateParams.pol;
                    $scope.transhipmentLoading.pod = $stateParams.pod;

                    if ($stateParams.pol.indexOf(",") != -1) {
                        pol = $stateParams.pol.split(",").join("','");

                        var polseqlise = $filter('filter')($scope.polSeqList, {
                            id : $scope.transhipmentLoading.polSequence
                        });
                        if (polseqlise != undefined && polseqlise.length > 0) {
                            $scope.transhipmentLoading.pol = polseqlise[0].pol;
                        }
                    }

                    if (Number($scope.transhipmentLoading.polSequence) >= Number($scope.transhipmentLoading.podSequence)) {
                        warningMsg += "<li> Please select pod sequence should be greater then pol sequence  </li>";
                        isValid = false;
                    }
                }

                /**/

                if (isValid) {
                    var objWholeData = {
                        'transhipmentLoadingHeader' : $scope.transhipmentLoading,
                        'transhipmentLoading' : selectedList,

                    };
                    console.log(objWholeData);

                    var myURL = 'app/transLoading/insert';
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

                        if (data.success == true) {
                            $('#assignvoyage').attr('disabled', false);
                            logger.logSuccess("Vessel and Voyage are assigned successfully !");
                            if (data.loadingIds == '' || data.loadingIds == undefined || data.loadingIds == null || data.loadingIds == 'null') {
                                $state.go('app.operations.loading.transhipmentLoading');
                            } else {
                                sharedProperties.setObject(data.loadingIds);
                                // logger.logSuccess("Vessel and Voyage are
                                // assigned successfully !");
                                $state.go('app.operations.loading.transhipmentLoading-container');
                            }
                        } else {
                            $('#assignvoyage').attr('disabled', false);
                            logger.logError(data.message);
                        }

                    }).error(function(data) {

                    });
                } else {
                    $('#assignvoyage').attr('disabled', false);
                    logger.logError("\n" + warningMsg);
                    isValid = true;
                }
            } else {
                $('#assignvoyage').attr('disabled', false);
                logger.logError("\n" + warningMsg);
                isValid = true;
            }

        }

        $scope.cancel = function() {
            $state.go('app.operations.loading.transhipmentLoading');
        };

    }
    ;

});

app.controller('TransLoadingSearchHelpCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
