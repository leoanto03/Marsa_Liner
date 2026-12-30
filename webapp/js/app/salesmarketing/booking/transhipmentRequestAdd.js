'use strict';
app.controller('transbookingAddCtrl', function($scope, $rootScope, $http, $stateParams, 
        $location, logger, $log, ngDialog, $modal, utilsService, $state,$filter) {
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.slotList=[];
    $scope.portList=[];
    $scope.voyagePort=[];
    $scope.stackList=[];
    $scope.mloList=[];
    var colsToHide=[];
    $scope.fpodPort=[];
    $scope.edit = false;
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.saveBooking = function(transbookingForm, headerDetails) {
        var errors = [];
        $scope.transBooking.bookReqDt = $('#bookReqDt').val();
        var isValid = true;
        var warningMsg = "";
        var detailList = bookingHandson.getData();
        if (detailList[0].mlo == '' && detailList[0].pol == '' && detailList[0].pot1 == '' && detailList[0].pot2 == '' && detailList[0].pot3 == '' && detailList[0].pot4 == '' && detailList[0].totTues == '')

        {
            warningMsg = "<li>Please create a Booking!</li>";
            isValid = false;
        }
        for ( var objVoyage in detailList) {
            var mlo = detailList[objVoyage].mlo;
            var pol = detailList[objVoyage].pol;
            var pot1 = detailList[objVoyage].pot1;
            var pot2 = detailList[objVoyage].pot2;
            var pot3 = detailList[objVoyage].pot3;
            var pot4 = detailList[objVoyage].pot4;
            var fpod = detailList[objVoyage].fpod;
            var weight = detailList[objVoyage].weight;
            
            var total = detailList[objVoyage].totTues;
            
            var objVoyageincr=parseInt(objVoyage)+1;
            var tNo = $scope.transBooking.transhipmentSelect;
            if (mlo != null) {
                
                
              
                
               
                if (pot1 != '' && pot2 != '' && pot1 != undefined && pot2 != undefined) {
                    if (pot1.indexOf('-') !=  -1 && pot2.indexOf('-') !=  -1 ) {
                        var pt=pot1.split("-");
                        var pt2=pot2.split("-");
                        if(Number(pt2[0])<=Number(pt[0])){
                       
                        warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select POT2 seq greater then POT1 seq!</li>";
                        isValid = false;   
                        }
                    }
                } else if (pot1 != '' && fpod != '' && pot1 != undefined && fpod != undefined) {
                        if (pot1.indexOf('-') !=  -1 && fpod.indexOf('-') !=  -1 ) {
                            var pt=pot1.split("-");
                            var pt2=fpod.split("-");
                            console.log()
                            if(Number(pt2[0])<=Number(pt[0])){
                           
                            warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select FPOD seq greater then POT1 seq!</li>";
                            isValid = false;   
                            }
                        }
                    }     
                
                if (pot1 != '' && pot2 != '' && pot1 != undefined && pot2 != undefined) {
                    if (pot1.indexOf('-') ==  -1 ) {
                      
                       
                        warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select POT1  port with seq!</li>";
                        isValid = false;
                    }
                        if(pot2.indexOf('-') ==  -1 ){
                            warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select POT2  port with seq!</li>";
                            isValid = false;
                        }
                        
                    
                } else if (pot1 != '' && fpod != '' && pot1 != undefined && fpod != undefined) {
                    if (pot1.indexOf('-') ==  -1 ) {
                      
                       
                        warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select POT1  port with seq!</li>";
                        isValid = false;
                    }
                        if(fpod.indexOf('-') ==  -1 ){
                            warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select FPOD  port with seq!</li>";
                            isValid = false;
                        }
                        
                    
                }        
                
                if (Number(weight) == 0 || weight == null || weight == undefined) {
                    warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Weight should not be "+weight +"!</li>";
                    isValid = false;
                }
                
                    if (pol != '' || pot1 != '' || pot2 != '' || fpod != '') {
                        if (mlo == '') {
                            warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select MLO!</li>";
                            isValid = false;
                        }
                    } else {

                    }
                    
                   
                    if (mlo != '' && (pol == null || pol == '') ) {
                        warningMsg=warningMsg+ "<li>Row :"+objVoyageincr+"- Please select POL!.</li>";
                        isValid = false;

                    }
                    if (mlo != '' && (pot1 == null || pot1 == '') ) {
                        warningMsg =warningMsg+ "<li>Row :"+objVoyageincr+"- Please select POT1!.</li>";
                        isValid = false;

                    }
                  

                    if (mlo != '' && (fpod == null || fpod == '')) {

                        warningMsg =warningMsg+"<li>Row :"+objVoyageincr+"- Please select FPOD!.</li>";
                        isValid = false;
                    }

                    if (mlo != '') {
                        if (total == '') {
                            warningMsg =warningMsg+ "<li>Row :"+objVoyageincr+"- Please fill value for containers!</li>";
                            isValid = false;
                        }

                    }
                    if (pot4 != '' && pot4 != null && (pot2 == '' || pot2 == null || pot1 == '' || pot1 == null || pot3 == '' || pot3 == null)) {
                        warningMsg =warningMsg+ "<li>Row :"+objVoyageincr+"- Please add perious  POT Port!.</li>";
                        isValid = false;

                    }
                    if (pot3 != '' && pot3 != null && (pot2 == '' || pot2 == null || pot1 == '' || pot1 == null)) {
                        warningMsg =warningMsg+ "<li>Row :"+objVoyageincr+"- Please add perious  POT Port!.</li>";
                        isValid = false;

                    }
                    
                    if (pot2 != '' && pot2 != null && (pot1 == '' || pot1 == null) ) {
                        warningMsg=warningMsg+ "<li>Row :"+objVoyageincr+"- Please add perious  POT Port!.</li>";
                        isValid = false;

                    }
                    
                    if (total != '') {

                        if (mlo == '') {
                            warningMsg=warningMsg+"<li>Row :"+objVoyageincr+"- Please select MLO!</li>";
                            isValid = false;
                        }

                    } else {

                    }
                

            

                
            }
        }

        if ($scope.transBooking.vesselId == '') {
            warningMsg =warningMsg+ "<li>Please Select Vessel Name !</li>";
            isValid = false;
        }
        if ($scope.transBooking.voyageNo == '') {
            warningMsg =warningMsg+ "<li>Please Select Voyage Code !</li>";
            isValid = false;
        }

        if ($scope.transBooking.slot == '') {

            warningMsg =warningMsg+ "<li>Please Select SLOT !</li>";
            isValid = false;
        }
        if (isValid) {

            $scope.transBooking.bookingRequestNo = $scope.bookingRequestNo;

            var objWholeData = {
                'transhipmentRequestHeader' : $scope.transBooking,
                'transhipmentBooking' : bookingHandson.getData()
            };

            var myURL = 'transbooking/request/inserttransbooking';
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
                    logger.logSuccess(data.message);
                    $state.go('app.salesmarketing.transhipmentbooking.list');
                    $scope.totaldata = data.listTranshipmentBookingBean;
                    bookingHandson.loadData($scope.totaldata);
                } else {
                    logger.logError(data.message);
                    
                }
            }).error(function(data) {

            });
        } else {
            logger.logError("\n" + warningMsg);
            isValid = true;
        }

    };
    $scope.totcont=0;
    $scope.twenty=0;
    $scope.fourty=0;
    $scope.toogsl=0;
    $scope.totals=0;
    $scope.laden=0;
    $scope.mdcont=0;
    $scope.transBooking = {
            bookReqDt : '',
            vesselId : '',
            voyageNo : '',
            slot : 'BA1000',
            transhipmentSelect : '1',
            sectorName : '',
            mode : "A",
            isEdit : false,
            transhipmentType : 'TRANSBOOKING',
            slotActName : '',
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
            
            tmi20 : 0,
            tmi40 : 0,
            tflexi20 : 0,
            tflexi40 : 0,
            tim51_20 : 0,
            tim51_40 : 0,
           /* new*/
     

        }
    $scope.today = function() {
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) {
            dd = '0' + dd
        }
        if (mm < 10) {
            mm = '0' + mm
        }
        var todaydate = dd + '/' + mm + '/' + yyyy;
        return todaydate;
    }
    $scope.allvoyageList=[];
    $scope.dropdown=function(){
        $scope.transBooking.bookReqDt=$scope.today();
        
        $http.get('transbooking/request/mlo').success(function(datas) {
            $scope.mloList = datas;
            updateSettings();
        }).error(function(data) {
        });
        $http.post('transbooking/request/allvoyage').success(function(data) {
            $scope.allvoyageList = data.voyageList;
        });
      
        
        $http.get('app/Quotation/getPort').success(function(datas) {
          
            angular.forEach(datas.lQuotationBean, function(value, key) {
                $scope.portList.push(value.id);
                
                
            });
            updateSettings();
        }).error(function(data) {

        });
        $http.get('transbooking/request/vessel').success(function(data) {
            $scope.vesselList = data.vesselList;
            updateSettings();
        }).error(function(data) {

        });
        $http.get('booking/request/stack').success(function(datas) {
          
            angular.forEach(datas, function(value, key) {
                $scope.stackList.push(value.stackCode);
                
             
            });
            
            updateSettings();
        }).error(function(data) {

        });
        $scope.hdslotList=[];
        $http.get('transbooking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
            angular.forEach(datas.slotList, function(value, key) {
                $scope.hdslotList.push(value.slotName);
                
             
            });
            
            
            updateSettings();
        }).error(function(data) {

        });
    }
   
    $scope.onchangeTransSelect = function(value) {
        var val = value;
        value = "";
        colsToHide = [];
        var intVal = parseInt(val);
        if (val == 1) {
            colsToHide.push(5);
            colsToHide.push(6);
            colsToHide.push(7);
           
            $scope.fpodPort= $scope.voyagePort;
        }
        if (val == 2) {
            colsToHide.push(6);
            colsToHide.push(7);
            $scope.fpodPort= $scope.portList ;
        }
        if (val == 3) {
            colsToHide.push(7);
        }
        updateSettings();
        $scope.transBooking.transhipmentSelect = val;
    };
    
  
    $scope.getColumnHeaders=function(){
        var globalHeaders = [ 'Cust','STACK', 'Sub Slot', 'POL', 'POT1', 'POT2', 'POT3', 'POT4', 'FPOD', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40',
                              'OOG20', 'OOG40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40','DI45', 'MI20', 'MI40', 'FLEXI20', 'FLEXI40', 'IM5120', 'IM5140','ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'SPECIAL', 'BILLING_TERMS',
                              'TOTAL_TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'Ex Voyage' , 'INVOICE TO', 'IM CHARGE', 'SHIPMENT'];
        
        return globalHeaders;
    }
    $scope.getColumndData=function(){
       var globalColumns = [ {
            data : 'mlo',
            type : 'autocomplete',
            source : $scope.mloList,
            strict: true,
            allowInvalid: true    
        }, {
            data : 'stackCode',
            type : 'autocomplete',
            source : angular.copy($scope.stackList)
        },{
            data : 'subSlot',
            type : 'autocomplete',
            source : angular.copy($scope.hdslotList)
        }, {
            data : 'pol',
            type : 'autocomplete',
            source : angular.copy($scope.portList),           
            strict: true,
            allowInvalid: true    
        }, {
            data : 'pot1',
            type : 'autocomplete',
            source : angular.copy($scope.voyagePort),          
            strict: true,
            allowInvalid: true    
        }, {
            data : 'pot2',
            type : 'autocomplete',
            source : angular.copy($scope.voyagePort),
            strict: true,
            allowInvalid: true    

        }, {
            data : 'pot3',
            type : 'autocomplete',
            source : angular.copy($scope.portList),
            strict: true,
            allowInvalid: true    
        }, {
            data : 'pot4',
            type : 'autocomplete',
            source : angular.copy($scope.portList),
            strict: true,
            allowInvalid: true    
        }, {
            data : 'fpod', 
            type : 'autocomplete',
            source : angular.copy($scope.fpodPort),
            strict: true,
            allowInvalid: true    
        }, {
            data : 'm20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'm40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'm45',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'd20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'd40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'd45',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'r20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'r40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'oog20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'oog40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'ri20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'ri40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'mh40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'dh40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'rh40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'di20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'di40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        },
        , {
            data : 'di45',
            type : 'numeric',
            validator : speedExp,
            allowInvalid : false
        },{
            data : 'mi20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'mi40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, 
        {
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
        }, 
        
        {
            data : 'flexi20',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'flexi40',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'im5120',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'im5140',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'special',
            type : 'autocomplete',
            source : [ "One-Off Rate",  "SPECIAL RATE", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
            "BREAKBULK" ,"VESSEL SKIPPING","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS",
            "MIXED IMCO","REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           	"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           	"AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort(),
            strict: true,
            allowInvalid: true    
        }, 
        
        {
            data : 'billingTerms',
            type : 'autocomplete',
            strict : false,
            allowInvalid : true,
            source : [  "SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR","WET BLUE SHIPMENTS", "MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls"].sort()
        },
        {
            data : 'totTues',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'weight',
            type : 'numeric',
            format : '0.00',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'oogsl',
            type : 'numeric',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'remarks',
            strict: true,
            allowInvalid: true    
        }, {
            data : 'wo',
            strict: true,
            allowInvalid: true    
        },{
            data:'exvoyage',
            type : 'autocomplete',
            source: angular.copy($scope.allvoyageList),
            strict: true,
            allowInvalid: true    
        },

        {
            data : 'invoiceToShort',
            type : 'autocomplete',
            source : [],
            strict: true,
            allowInvalid: true    
        }, {
            data : 'imCharge',
            type : 'autocomplete',
            source : ["DIRECT", "IN-DIRECT"],
            strict: true,
            allowInvalid: true    
        }, {
            data : 'shipment',
            type : 'autocomplete',
            source : ["FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO","HK/CY","CY/HK","CY/CY","FI/TK","TK/FO"],
            strict: true,
            allowInvalid: true    
        }

        ];
      return globalColumns;
    }
    $scope.getWeight = function(vesselId, sectorId) {
        $http.get('booking/request/weight?vessel=' + vesselId + '&sector=' + sectorId).success(function(datas) {

            $scope.initailweight = datas;

        }).error(function(datas) {
        });

    };

    $scope.dropdown();
    $scope.$watch('transBooking.voyageNo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {           
            $http.post('transbooking/request/service', newValue).success(function(data) {
                $scope.transBooking.sectorId = data.serviceList[0].id;
                $scope.transBooking.sectorName = data.serviceList[0].sectorName;     
                $scope.getCapacity($scope.transBooking.vesselId, $scope.transBooking.sectorId);
                $scope.getWeight($scope.transBooking.vesselId, $scope.transBooking.sectorId);
                
                
                $scope.totaldata =[];
                
        
            $http.post('transbooking/request/addedittranshipment', newValue).success(function(sdata) {
                console.log("sdata+++++++++++++++++++++++++")
                console.log(sdata)
                $scope.totaldata = sdata.listTranshipmentBookingBean;
                bookingHandson.loadData($scope.totaldata);
                var myData=$scope.totaldata;
                $scope.bookingsplitteus=[];
                var a, w, total = 0, twenty = 0, fourty = 0, laden = 0, mdcont = 0, totcont = 0, weight = 0,fw=0,tw=0,ld=0,md=0,cont=0;
                angular.forEach(myData, function(value, key) {
                    console.log(myData);
                    a = 0;
                    w = 0;
                    var transSelect = $scope.transBooking.transhipmentSelect;
                    var weight = (value.weight == null) ? 0 : value.weight;
                    var weights = 0;
                    var M20 = (value.m20 == null) ? 0 : value.m20;
                    var M40 = (value.m40 == null) ? 0 : value.m40;
                    var M45 = (value.m45 == null) ? 0 : value.m45;
                    var D20 = (value.d20 == null) ? 0 : value.d20;
                    var D40 = (value.d40 == null) ? 0 : value.d40;
                    var D45 = (value.d45 == null) ? 0 : value.d45;
                    var R20 = (value.r20 == null) ? 0 : value.r20;
                    var R40 = (value.r40 == null) ? 0 : value.r40;
                    var OOG20 = (value.oog20 == null) ? 0 : value.oog20;
                    var OOG40 = (value.oog40 == null) ? 0 : value.oog40;
                    var RI20 = (value.ri20 == null) ? 0 : value.ri20;
                    var RI40 = (value.ri40 == null) ? 0 : value.ri40;

                    var MH20 = (value.mh40 == null) ? 0 : value.mh40;
                    var DH40 = (value.dh40 == null) ? 0 : value.dh40;
                    var RH40 = (value.rh40 == null) ? 0 : value.rh40;
                    var DI20 = (value.di20 == null) ? 0 : value.di20;
                    var DI40 = (value.di40 == null) ? 0 : value.di40;
                    var MI20 = (value.mi20 == null) ? 0 : value.mi20;
                    var MI40 = (value.mi40 == null) ? 0 : value.mi40;
                    var FLEXI20 = (value.flexi20 == null) ? 0 : value.flexi20;
                    var FLEXI40 = (value.flexi40 == null) ? 0 : value.flexi40;
                    var IM5120 = (value.im5120 == null) ? 0 : value.im5120;
                    var IM5140 = (value.im5140 == null) ? 0 : value.im5140;
                    var SL = (value.special == null) ? 0 : value.special;
                    var BL = (value.billingTerms == null) ? 0 : value.billingTerms;
                    var oogsl = (value.oogsl == null) ? 0 : value.oogsl;   
                    var fulltotal = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) +
                    2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) +
                    1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) 
                    + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) 
                     + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40))
                      + 1 * (isNaN(parseInt(IM5120)) ? 0 : parseInt(IM5120)) + 2 * (isNaN(parseInt(IM5140)) ? 0 : parseInt(IM5140))+ 
                    1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) +1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)) +
                    2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                    
                    w = 1 * (isNaN(parseInt(weight)) ? 0 : parseInt(weight));
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20));
                    fw = (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                    ld = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40));
                    md = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45));
                    cont = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                    total += fulltotal;
                    weights += w;
                    twenty += tw;
                    fourty += fw;
                    laden += ld;
                    mdcont += md;
                    totcont += cont;
                    $scope.totals = total;
                    $scope.weight = weights;
                    $scope.twenty = twenty;
                    $scope.fourty = fourty;
                    $scope.laden = laden;
                    $scope.mdcont = mdcont;
                    $scope.totcont = totcont;

                    $scope.transBooking.tm20 = $scope.transBooking.tm20 + M20;
                    $scope.transBooking.tm40 = $scope.transBooking.tm40 + M40;
                    $scope.transBooking.tm45 = $scope.transBooking.tm45 + M45;
                    $scope.transBooking.td20 = $scope.transBooking.td20 + D20;
                    $scope.transBooking.td40 = $scope.transBooking.td40 + D40;
                    $scope.transBooking.td45 = $scope.transBooking.td45 + D45;
                    $scope.transBooking.tr20 = $scope.transBooking.tr20 + R20;
                    $scope.transBooking.tr40 = $scope.transBooking.tr40 + R40;
                    $scope.transBooking.toog20 = $scope.transBooking.toog20 + OOG20;
                    $scope.transBooking.toog40 = $scope.transBooking.toog40 + OOG40;
                    $scope.transBooking.tri20 = $scope.transBooking.tri20 + RI20;
                    $scope.transBooking.tri40 = $scope.transBooking.tri40 + RI40;

                    $scope.transBooking.tmh40 = $scope.transBooking.tmh40 + MH20;
                    $scope.transBooking.tdh40 = $scope.transBooking.tdh40 + DH40;
                    $scope.transBooking.trh40 = $scope.transBooking.trh40 + RH40
                    $scope.transBooking.tdi20 = $scope.transBooking.tdi20 + DI20
                    $scope.transBooking.tdi40 = $scope.transBooking.tdi40 + DI40
                    $scope.transBooking.tmi20 = $scope.transBooking.tmi20 + MI20
                    $scope.transBooking.tmi40 = $scope.transBooking.tmi40 + MI40
                    $scope.transBooking.tflexi20 = $scope.transBooking.tflexi20 + FLEXI20
                    $scope.transBooking.tflexi40 = $scope.transBooking.tflexi40 + FLEXI40
                    $scope.transBooking.tim51_20 = $scope.transBooking.tim51_20 + IM5120
                    $scope.transBooking.tim51_40 = $scope.transBooking.tim51_40 + IM5140

                    

                });

                var jsonbookspl = {
                    slot : $scope.transBooking.slotActName,
                    total : $scope.totals,
                    weight : $scope.weight
                }
                $scope.bookingsplitteus.push(jsonbookspl);

                $scope.getCapacity($scope.transBooking.vesselId, $scope.transBooking.sectorId);
                $scope.getWeight($scope.transBooking.vesselId, $scope.transBooking.sectorId);
                $scope.onChangePriorityAndSlot($scope.transBooking.vesselId, $scope.transBooking.sectorId);

            }).error(function(data) {
            });
            
            }).error(function(data) {
            });
            $http.post('booking/request/pod', newValue).success(function(datas) {                
                
                angular.forEach(datas, function(value, key) {
                    $scope.voyagePort.push(value.portCode);
                    $scope.fpodPort= $scope.voyagePort;
                });
                
                    
                updateSettings();
           });
        }else{
            $scope.transBooking.sectorId = '';
            $scope.transBooking.sectorName = ''; 
        }
    });
    $scope.$watch('transBooking.vesselId', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {         
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            });
          
        } else {
            $scope.transBooking.voyageNo = '';
            $scope.transBooking.sectorId = '';
            $scope.voyageList = [];
        }
    });
    $scope.alertMessage = function(index, amount) {
        //alert(index);
        //alert(amount);
        var dataVal= angular.copy(bookingHandson.getData());
        if(amount ===1 && dataVal !=undefined){
            if(dataVal[index].bookingDetailId !="" && dataVal[index].bookingDetailId !=undefined){
            ngDialog.openConfirm().then(function() {
                var myURL = '/transbooking/request/deleteTranshipmentBooking';
                $http({
                    url : myURL,
                    data : dataVal[index].bookingDetailId,
                    method : 'post',
                    dataType : 'json',
                    headers : {
                        'Accept' : 'application/json',
                        'Content-Type' : 'application/json'
                    }
                }).success(function(data) {
                    if (data.success == true) {
                       
                        logger.logSuccess(data.message);
                        if(data.message=='T/S BOOKING deleted successfully'){
                            dataVal.splice(index,amount)
                            bookingHandson.loadData(dataVal);                                                    
                            $scope.reloadGrid();
                        }
                      
                    } else
                        logger.logError("Error in Delete TranshipmentBooking!");
                }).error(function(data) {
                    logger.logError("Error in Delete TranshipmentBooking!");
                });

            }, function(reason) {
                console.log('Modal promise rejected. Reason: ', reason);
            });
            }
            
            else{ 
                dataVal.splice(index,amount)
                bookingHandson.loadData(dataVal);
            }
        }
      

};
$scope.reloadGrid = function(){
    var rlen = bookingHandson.countRows();
    var m20 = isNaN(bookingHandson.getDataAtCell(rlen-1, 7)) ? 0 : bookingHandson.getDataAtCell(rlen-1, 7);  
    if(m20 == null)
        {
        bookingHandson.setDataAtCell(rlen, 7, 0,'edit');
        }
    else
        {
        bookingHandson.setDataAtCell(rlen, 7, m20,'edit');
        }
}


    var myData=[],container = document.getElementById('transbookingHandson'), save = $('save'), bookingHandson;
    
    bookingHandson = new Handsontable(container, {


        data : myData,
        //minSpareRows : 1,
        fixedColumnsLeft : 4,
        rowHeaders: true,
        manualColumnFreeze : true,
        stretchH : 'all',
      //  contextMenu : true,
        contextMenu: ['make_read_only', 'alignment', 'remove_row'],
        nativeScrollbars : true,
        formulas : true,
        autoWrapRow : true,
        minSpareRows : 1,
   //     colWidths : [ 100, 100, 100, 100, 100, 100, 100, 100, 100, 90, 60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 60, 80, 80, 80, 100, 90, 90, 90, 90, 90, 90, 100, 100,100 ],
        colHeaders :$scope.getColumnHeaders(),
        columns : $scope.getColumndData(),
      /*  cell : [ {
            row : 2,
            col : 3,
            readOnly : true
        } ],*/

        cells : function(row, col, prop) {
            var cellProperties = {};
            if (prop == 'TOTAL_TUES') {
                cellProperties.readOnly = true;
            } else {
                cellProperties.readOnly = false;
            }
            return cellProperties;
        },
        beforeRemoveRow: function(index, amount){
            var isTrue = false;
            console.log(bookingHandson.getData());
          return $scope.alertMessage(index, amount);
            
            },
        afterChange : function(change, source) {

            if (source === 'convert')
                return;

            if (change != null) {

                var rownum = change[0][0];

                if (change[0][1] == 'mh40') {

                    var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                    var M45 = bookingHandson.getDataAtRowProp(rownum, 'm45');
                    var MH40 = bookingHandson.getDataAtRowProp(rownum, 'mh40');
                    
                    var tmi40 = M40 + M45;
                    if (MH40 > tmi40) {
                        bookingHandson.setDataAtRowProp(rownum, 'mh40', 0, 'convert');
                        logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        return;
                    }
                }
                if (change[0][1] == 'dh40') {

                    var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                    var D45 = bookingHandson.getDataAtRowProp(rownum, 'd45');
                    var DH40 = bookingHandson.getDataAtRowProp(rownum, 'dh40');
                    ;
                    var tDi40 = D40 + D45;
                    if (DH40 > tDi40) {
                        bookingHandson.setDataAtRowProp(rownum, 'dh40', 0, 'convert');
                        logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        return;
                    }
                }
                if (change[0][1] == 'rh40') {

                    var RH40 = bookingHandson.getDataAtRowProp(rownum, 'rh40');
                    var R4O = bookingHandson.getDataAtRowProp(rownum, 'r40');
                    
                    if (RH40 > R4O) {

                        bookingHandson.setDataAtRowProp(rownum, 'rh40', 0, 'convert');
                        logger.logError("RH40 value should be less than or equal to R4O!");
                        return;
                    }
                }
                if (change[0][1] == 'di20') {

                    var DI20 = bookingHandson.getDataAtRowProp(rownum, 'di20');
                    var D20 = bookingHandson.getDataAtRowProp(rownum, 'd20');
                    if (DI20 > D20) {
                        bookingHandson.setDataAtRowProp(rownum, 'di20', 0, 'convert');
                        logger.logError("DI20 value should be less than or equal to D20!");
                        return;
                    }
                }

                if (change[0][1] == 'di40') {

                    var DI40 = bookingHandson.getDataAtRowProp(rownum, 'di40');
                    var D40 = bookingHandson.getDataAtRowProp(rownum, 'd40');
                    if (DI40 > D40) {
                        bookingHandson.setDataAtRowProp(rownum, 'di40', 0, 'loadData');
                        logger.logError("DI40 value should be less than or equal to D40!");
                        return;
                    }
                }

                if (change[0][1] == 'mi20') {

                    var MI20 = bookingHandson.getDataAtRowProp(rownum, 'mi20');
                    var M20 = bookingHandson.getDataAtRowProp(rownum, 'm20');
                    if (MI20 > M20) {
                        bookingHandson.setDataAtRowProp(rownum, 'mi20', 0, 'convert');
                        logger.logError("MI20 value should be less than or equal to M20!");
                        return;
                    }
                }

                if (change[0][1] == 'mi40') {

                    var MI40 = bookingHandson.getDataAtRowProp(rownum, 'mi40');
                    var M40 = bookingHandson.getDataAtRowProp(rownum, 'm40');
                    if (MI40 > M40) {
                        bookingHandson.setDataAtRowProp(rownum, 'mi40', 0, 'convert');
                        logger.logError("MI40 value should be less than or equal to M40!");
                        
                        return;
                    }
                }

             

                if (change[0][1] == 'mlo') {
                    
                    bookingHandson.setDataAtRowProp(rownum, 'stackCode', 'VERESK', 'convert');
                }

                var rlen = bookingHandson.countRows();
                var a = 0, total = 0, weight = 0, w = 0;
                var twenty = 0, fourty = 0, tw = 0, fw = 0, laden = 0, ld = 0, mdcont = 0, md = 0, cont = 0, totcont = 0;
                //if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || change[0][1] == 'weight' || change[0][1] == 'oogsl') {

                $scope.transBooking.tm20 = 0.0;
                $scope.transBooking.tm40 = 0.0;
                $scope.transBooking.tm45 = 0.0;
                $scope.transBooking.td20 = 0.0;
                $scope.transBooking.td40 = 0.0;
                $scope.transBooking.td45 = 0.0;
                $scope.transBooking.tr20 = 0.0;
                $scope.transBooking.tr40 = 0.0;
                $scope.transBooking.toog20 = 0.0;
                $scope.transBooking.toog40 = 0.0;
                $scope.transBooking.tri20 = 0.0;
                $scope.transBooking.tri40 = 0.0;
                $scope.transBooking.tmh40 = 0.0;
                $scope.transBooking.tdh40 = 0.0;
                $scope.transBooking.trh40 = 0.0;
                $scope.transBooking.tdi20 = 0.0;
                $scope.transBooking.tdi40 = 0.0;
                $scope.transBooking.tmi20 = 0.0;
                $scope.transBooking.tmi40 = 0.0;
                $scope.transBooking.tflexi20 = 0.0;
                $scope.transBooking.tflexi40 = 0.0;
                $scope.transBooking.tim51_20 = 0.0;
                $scope.transBooking.tim51_40 = 0.0;

                $scope.totals = 0;
                $scope.weight = 0;
                $scope.twenty = 0;
                $scope.fourty = 0;
                $scope.laden = 0;
                $scope.mdcont = 0;
                $scope.totcont = 0;
                for (var colIndex = 0; colIndex < rlen; colIndex++) {
                    a = 0;
                    w = 0;
                    var transSelect = $scope.transBooking.transhipmentSelect;
                    var weigh = (bookingHandson.getDataAtRowProp(colIndex, 'weight') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'weight');
                    var M20 = (bookingHandson.getDataAtRowProp(colIndex, 'm20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'm20');
                    var M40 = (bookingHandson.getDataAtRowProp(colIndex, 'm40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'm40');
                    var M45 = (bookingHandson.getDataAtRowProp(colIndex, 'm45') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'm45');
                    var D20 = (bookingHandson.getDataAtRowProp(colIndex, 'd20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'd20');
                    var D40 = (bookingHandson.getDataAtRowProp(colIndex, 'd40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'd40');
                    var D45 = (bookingHandson.getDataAtRowProp(colIndex, 'd45') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'd45');
                    var R20 = (bookingHandson.getDataAtRowProp(colIndex, 'r20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'r20');
                    var R40 = (bookingHandson.getDataAtRowProp(colIndex, 'r40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'r40');
                    var OOG20 = (bookingHandson.getDataAtRowProp(colIndex, 'oog20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'oog20');
                    var OOG40 = (bookingHandson.getDataAtRowProp(colIndex, 'oog40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'oog40');
                    var RI20 = (bookingHandson.getDataAtRowProp(colIndex, 'ri20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'ri20');
                    var RI40 = (bookingHandson.getDataAtRowProp(colIndex, 'ri40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'ri40');
                    var MH20 = (bookingHandson.getDataAtRowProp(colIndex, 'mh40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'mh40');
                    var DH40 = (bookingHandson.getDataAtRowProp(colIndex, 'dh40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'dh40');
                    var RH40 = (bookingHandson.getDataAtRowProp(colIndex, 'rh40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'rh40')
                    var DI20 = (bookingHandson.getDataAtRowProp(colIndex, 'di20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'di20')
                    var DI40 = (bookingHandson.getDataAtRowProp(colIndex, 'di40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'di40')
                    var MI20 = (bookingHandson.getDataAtRowProp(colIndex, 'mi20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'mi20')
                    var MI40 = (bookingHandson.getDataAtRowProp(colIndex, 'mi40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'mi40')
                    var FLEXI20 = (bookingHandson.getDataAtRowProp(colIndex, 'flexi20') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'flexi20')
                    var FLEXI40 = (bookingHandson.getDataAtRowProp(colIndex, 'flexi40') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'flexi40')
                    var IM5120 = (bookingHandson.getDataAtRowProp(colIndex, 'im5120') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'im5120')
                    var IM5140 = (bookingHandson.getDataAtRowProp(colIndex, 'im5140') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'im5140')
                            var oogsl = (bookingHandson.getDataAtRowProp(colIndex, 'oogsl') == null) ? 0 : bookingHandson.getDataAtRowProp(colIndex, 'oogsl')
                            
                    if (rownum == colIndex) {

                        a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 
                        2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 
                        2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 
                        1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 
                        1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) +
                        1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) +
                        1 * (isNaN(parseInt(IM5120)) ? 0 : parseInt(IM5120)) + 2 * (isNaN(parseInt(IM5140)) ? 0 : parseInt(IM5140)) +
                        1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)) +
                        2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                        bookingHandson.setDataAtRowProp(rownum, 'totTues', a, 'convert')
                    }
                    var fulltotal = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 
                    2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) 
                    + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) +
                    2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 
                    1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) +
                    1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) +
                    2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 
                    1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) +
                    1 * (isNaN(parseInt(IM5120)) ? 0 : parseInt(IM5120)) + 2 * (isNaN(parseInt(IM5140)) ? 0 : parseInt(IM5140)) +
                    1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20))+ 
                    1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                    
                    
                    w = 1 * (isNaN(parseFloat(weigh)) ? 0 : parseFloat(weigh));
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20));
                    fw = (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                    ld = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40));
                    md = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45));
                    cont = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40));
                    total += fulltotal;
                    weight += w;
                    twenty += tw;
                    fourty += fw;
                    laden += ld;
                    mdcont += md;
                    totcont += cont;
                    $scope.totals = total;
                    $scope.weight = weight;
                    $scope.twenty = twenty;
                    $scope.fourty = fourty;
                    $scope.laden = laden;
                    $scope.mdcont = mdcont;
                    $scope.totcont = totcont;

                 
                    $scope.transBooking.tm20 = $scope.transBooking.tm20 + M20;
                    $scope.transBooking.tm40 = $scope.transBooking.tm40 + M40;
                    $scope.transBooking.tm45 = $scope.transBooking.tm45 + M45;
                    $scope.transBooking.td20 = $scope.transBooking.td20 + D20;
                    $scope.transBooking.td40 = $scope.transBooking.td40 + D40;
                    $scope.transBooking.td45 = $scope.transBooking.td45 + D45;
                    $scope.transBooking.tr20 = $scope.transBooking.tr20 + R20;
                    $scope.transBooking.tr40 = $scope.transBooking.tr40 + R40;
                    $scope.transBooking.toog20 = $scope.transBooking.toog20 + OOG20;
                    $scope.transBooking.toog40 = $scope.transBooking.toog40 + OOG40;
                    $scope.transBooking.tri20 = $scope.transBooking.tri20 + RI20;
                    $scope.transBooking.tri40 = $scope.transBooking.tri40 + RI40;

                    $scope.transBooking.tmh40 = $scope.transBooking.tmh40 + MH20;
                    $scope.transBooking.tdh40 = $scope.transBooking.tdh40 + DH40;
                    $scope.transBooking.trh40 = $scope.transBooking.trh40 + RH40
                    $scope.transBooking.tdi20 = $scope.transBooking.tdi20 + DI20
                    $scope.transBooking.tdi40 = $scope.transBooking.tdi40 + DI40
                    $scope.transBooking.tmi20 = $scope.transBooking.tmi20 + MI20
                    $scope.transBooking.tmi40 = $scope.transBooking.tmi40 + MI40
                    $scope.transBooking.tflexi20 = $scope.transBooking.tflexi20 + FLEXI20
                    $scope.transBooking.tflexi40 = $scope.transBooking.tflexi40 + FLEXI40
                    $scope.transBooking.tim51_20 = $scope.transBooking.tim51_20 + IM5120
                    $scope.transBooking.tim51_40 = $scope.transBooking.tim51_40 + IM5140
                }

                $scope.$digest();
                    
                //}
                var obj = $filter('filter')($scope.slotList, {
                    id : $scope.transBooking.slot
                });

                $scope.bookingsplitteus = [];
                var jsonbookspl = {
                    slot : obj[0].slotName,
                    total : $scope.totals,
                    weight : $scope.weight
                }
                $scope.bookingsplitteus.push(jsonbookspl);

                console.log($scope.transBooking.vesselId + "," + $scope.transBooking.sectorId);
                if ($scope.vesselcapacity == undefined || $scope.vesselcapacity == '' || $scope.vesselcapacity == null) {
                    $scope.getCapacity($scope.transBooking.vesselId, $scope.transBooking.sectorId);
                }
                console.log($scope.transBooking.vesselId + "," + $scope.transBooking.sectorId)
                $scope.onChangePriorityAndSlot($scope.transBooking.vesselId, $scope.transBooking.sectorId);
                if ($scope.vesselcapacity > 0) {
                    $scope.graph($scope.vesselcapacity, $scope.totals);
                }
                console.log($scope.transBooking);

            }
        }

    
    });
    $scope.getCapacity = function(vesselId, sectorId) {
        $http.get('transbooking/request/vesselcapacity?vessel=' + vesselId + '&sector=' + sectorId).success(function(datas) {
            $scope.vesselcapacity = datas;
            if ($scope.vesselcapacity > 0) {
                $scope.graph($scope.vesselcapacity, $scope.totals);
            }

        }).error(function(datas) {
        });
    };

    $scope.onChangePriorityAndSlot = function(vesselId, sectorId) {
        var bookingDate = $scope.today();

        var dataObject = {
            bookingDate : bookingDate,
            vesselId : vesselId,
            sectorId : sectorId
        };

        $http.post('booking/request/priorityloadingandallocation', dataObject).success(function(data) {
            $scope.priorityList = data.listBookingRequestBean;
            $scope.allocationList = data.allocationList;
            console.log("---priorityloadingandallocation---");
            console.log($scope.allocationList);
            console.log($scope.priorityList);
            $scope.fetchOnChangeSlot();

        }).error(function(data) {
        });

    }
    $scope.fetchOnChangeSlot = function() {
        console.log($scope.bookingsplitteus);
        angular.forEach($scope.bookingsplitteus, function(booking, k) {

            angular.forEach($scope.allocationList, function(value, key) {
                console.log($scope.allocationList);
                if (value.slotName == booking.slot) {
                    console.log(value.slotName + "==" + booking.slot);
                    $scope.allocationList[key].slotutilteus = booking.total;
                    $scope.allocationList[key].slotutilweight = booking.weight;

                    $scope.allocationList[key].slotutilpercentage = parseFloat(((isNaN(parseFloat($scope.allocationList[key].slotutilteus)) ? 0 : parseFloat($scope.allocationList[key].slotutilteus)) / (isNaN(parseFloat($scope.allocationList[key].slotallocteus)) ? 0 : parseFloat($scope.allocationList[key].slotallocteus))) * 100).toFixed(2);

                    $scope.allocationList[key].slotweightpercentage = parseFloat(((isNaN(parseFloat($scope.allocationList[key].slotutilweight)) ? 0 : parseFloat($scope.allocationList[key].slotutilweight)) / (isNaN(parseFloat($scope.allocationList[key].slotallocweight)) ? 0 : parseFloat($scope.allocationList[key].slotallocweight))) * 100).toFixed(2);
                }
            });
        });
    }
    $scope.cancel = function() {
        $state.go('app.salesmarketing.transhipmentbooking.list');
    }
    $scope.graph = function(vesselcapacity, graphTeus) {
        console.log(vesselcapacity + " graphTeus " + graphTeus);
        if (vesselcapacity > 0) {
            var unUtilizedCapacity = vesselcapacity - $scope.totals;
            $('#container').highcharts({
                chart : {
                    type : 'column',
                    width : 500,
                },
                title : {
                    text : 'Vessel Allocation'
                },
                xAxis : {
                    categories : [ 'Vessel Capacity' ]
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
                    color : 'Green',
                    name : 'Un Utilized Capacity',
                    data : [ unUtilizedCapacity ]
                }, {
                    color : 'red',
                    name : 'Utilized Capacity',
                    data : [ graphTeus ]
                } ]
            });
        }

    }
    $scope.graph(0, 0);

    function updateSettings() {
        var newCols = [];
        var newHeaders = [];
        var globalColumns=$scope.getColumndData();
        var globalHeaders=$scope.getColumnHeaders();
        for (var i = 0; i < globalColumns.length; i++) {
            if (colsToHide.indexOf(i) === -1) {
                newCols.push(globalColumns[i]);
                newHeaders.push(globalHeaders[i]);
            }
        }
        bookingHandson.updateSettings({
            columns : newCols,
            colHeaders : newHeaders
        });
    }
    $scope.onchangeTransSelect($scope.transBooking.transhipmentSelect);
});

app.controller('TransbookingViewCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,  $state,
        utilsService,transhipmentService,sharedProperties) {
    
    $scope.transbookingRequest = {
            bookReqDt : '',
            vesselId : '',
            vesselName : '',
            voyageNo : '',
            sectorId : '',
            sectorName : ''
    }
    $scope.TransbookingRequestDetail = [];
    
    var path = $location.path();
    var splitPath = path.split("/");
    var bookingRequestNo = splitPath[splitPath.length - 1];
          $http.get('transbooking/request/edittransbooking?bookingRequestId=' + bookingRequestNo).success(function(datas) {   

               $scope.transbookingRequest.bookReqDt = datas.transhipmentRequestHeader.bookReqDt;
                $scope.transbookingRequest.vesselId = datas.transhipmentRequestHeader.vesselId;
                $scope.transbookingRequest.voyageNo = datas.transhipmentRequestHeader.voyageNo;
                $scope.transbookingRequest.sectorId = datas.transhipmentRequestHeader.sectorId; 
                $scope.TransbookingRequestDetail  =  datas.transhipmentBooking;
                console.log(" view data");
                console.log( $scope.TransbookingRequestDetail);
                                                 

});
    
    $scope.cancelView = function() {
        $state.go('app.salesmarketing.transhipmentbooking.list');
    }; 
    

});

app.factory('transhipmentService',function($http,$q,logger){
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