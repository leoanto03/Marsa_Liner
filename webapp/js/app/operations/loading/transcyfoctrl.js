app.filter('sumByKey', function () {
    return function (data, key) {
        if (typeof (data) === 'undefined' || typeof (key) === 'undefined') {
            return 0;
        }

        var sum = 0;
        for (var i = data.length - 1; i >= 0; i--) {
            sum += isNaN(parseFloat(data[i][key]))?0:parseFloat(data[i][key]);
        }

        return sum;
    };
});


app.controller('transcyfoCtrl', function($scope, $rootScope,validationService,sharedProperties,toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {



    $scope.transLoadingList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];

    $scope.transhipmentLoading = {

        vesselId : '',
        voyageId : '',
        polSequence : '',
        podSequence : '',
        pol : '',
        pod : ''
    };

    var pol = $stateParams.pol;
    var pod = $stateParams.pod;
    var fpod = $stateParams.fpod;
    var shipType = $stateParams.shipType;
    
    $scope.multipol=false;
    $scope.transhipmentLoading.pot=$stateParams.pol;
    if($stateParams.pol.indexOf(",")!=-1){
        pol=$stateParams.pol.split(",").join("','");
        $scope.multipol=true;
    }
    
    $scope.transhipmentLoading.fpod=$stateParams.pod;
    $scope.transhipmentLoading.finalpod=$stateParams.fpod;
    var exvoyage = $stateParams.exvoyage;
    var obj={
            port:pol,
            pod:pod,
            pod:pod,
            voyage:exvoyage,
            shipType:shipType
    }
    $scope.cureobj=[];
    $scope.stackList=[];
    $scope.hansonpol=[];
    $scope.subslotList=[];

        
     
   $scope.calculationdata=[];
   $http.get('booking/request/stack').success(function(stackdatas) {

       angular.forEach(stackdatas, function(value, key) {
           $scope.stackList.push(value.stackCode);

       });
    $http.post('app/transCyfo/transSummary',obj).success(function(data) {
        if(data.success==true){
                if(data.transSummaryBean!=undefined && data.transSummaryBean.length>0){
                    $scope.calculationdata=data.transSummaryBean;
                    data.transSummaryBean.sort(function(a, b){
                        var nameA=a.voyage.toLowerCase(), nameB=b.voyage.toLowerCase();
                        var nameAM=a.voyage.toLowerCase(), nameBM=b.voyage.toLowerCase()
                        if (nameA < nameB){                  
                                return -1                 
                        } //sort string ascending
                       
                        if (nameA > nameB)
                         return 1
                        return 0 //default return value (no sorting)
                       })
                       
                    $scope.cureobj=data.transSummaryBean;
                    $scope.payerList= $scope.cureobj[0].payerList;
                    handson(angular.copy(data.transSummaryBean));
                }
                else{
                    logger.logError("No records found");
                    $location.path("/home/dashboard")
                }
          
        }else{
            logger.logError(data.message);
            $location.path("/home/dashboard")
        }
        

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
   }).error(function(data) {
       logger.logError("Error Please Try Again");
   });

 
    $http.get('app/transCyfo/vessel?pol=' + pol + '&pod=' + pod + '').success(function(data) {
        $scope.vesselList = data.vesselList;
    });

    $scope.$watch('transhipmentLoading.vesselId', function(newValue, oldValue) {
        $scope.transhipmentLoading.voyageId = '';
        $scope.voyageList = [];
        if (newValue != '') {
            $scope.onChangeVessel($scope.transhipmentLoading.vesselId, pol, pod);
        }
    });

    //Get Voyage dropDown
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
            if(newValue =='ITT'){
                if(pod!=fpod){
                    pol=pol+","+pod+","+fpod; 
                }else{
                    pol=pol+","+pod; 
                }
                             
            }
            $scope.getpolSeqValues($scope.transhipmentLoading.voyageId, pol);
            $scope.getpodSeqValues($scope.transhipmentLoading.voyageId, pod);
        }
    });
    $scope.$watch('transhipmentLoading.polSequence', function(newValue, oldValue) {
       
           
        $scope.transhipmentLoading.podSeq = '';
        if (newValue != '' && $scope.transhipmentLoading.voyageId =='ITT' ) {     
            $scope.podSeqList = [];
            $scope.getpodSeqValues($scope.transhipmentLoading.voyageId, newValue);
        }
    });
    

    $scope.getpolSeqValues = function(voyageId, pol) {
        $http.get('app/transCyfo/getPolSeq?voyageId=' + voyageId + '&pol=' + pol + '').success(function(data) {
            console.log("data-pol values");
            console.log(data);
            $scope.polSeqList = data.polSeqList;

        });
    };
    $scope.getpodSeqValues = function(voyageId, pod) {
        
       
    
        $http.get('app/transCyfo/getPodSeq?voyageId=' + voyageId + '&pod=' + pod + '').success(function(data) {

            console.log("data-pod values");
            console.log(data);
            $scope.podSeqList = data.podSeqList;

        });
    };
    
    
    


    //handson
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

        var globalHeaders = [ 'Select', 'Ex-Voyage','Rotation', 'Origin Port', 'Load Port', 'POT1', 'POT2', 'POT3', 'FPOD', 'Cust','SUB SLOT','STACK',  'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'R120', 'R140', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'MI20', 'MI40', 'FLEXI20','FLEXI40','IM5120', 'IM5140','SPECIAL', 'TOTAL_TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE TO', 'IM CHARGE','BILLING TERMS', 'SHIPMENT' ];

        var globalColumns = [ {
            data : 'select',
            type : 'checkbox'
        }, {
            data : 'voyage',

        }, {
            data : 'rotation',

        }, {
            data : 'originport',

        }, {
            data : 'pol',

        }, {
            data : 'pot1',

        }, {
            data : 'pot2',

        }, {
            data : 'pot3',

        }, {
            data : 'pod',

        },  {
            data : 'customershortname',

        }, {
            data : 'subslotname',

        },{
            data : 'stack' ,
            type : 'autocomplete',
            source : angular.copy($scope.stackList),
        },{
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
            data : 'imc5120',
            type : 'numeric'
        }, {
            data : 'imc5140',
            type : 'numeric'
        }, {
            data : 'specialrate',
            type : 'autocomplete',
            source : [ "One-Off Rate",  "OVERWEIGHT UNITS", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
            "BREAKBULK","VESSEL SKIPPING" ,"SPECIAL RATE","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS",
            "MIXED IMCO","REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           	"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           	"AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()
         
        }, {
            data : 'totalteus',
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
            data : 'payerid',
            type : 'autocomplete',
            source :angular.copy($scope.payerList)
        }, {
            data : 'imCharge',
            type : 'autocomplete',
            source : [ "DIRECT", "IN-DIRECT" ]
        },{
            data : 'billingTerms',
            type : 'autocomplete',
            strict : false,
            allowInvalid : true,
            source : [  "SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR","WET BLUE SHIPMENTS", "MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls" ].sort()
        }, {
            data : 'shipment',
            type : 'autocomplete',
            source :["FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO","HK/CY","CY/HK","CY/CY","FI/TK","TK/FO"]

        },

        ]
        var container = document.getElementById('transLoadingHandson'), save = $('save'), transLoadingHandson;
        transLoadingHandson = new Handsontable(container, {
            data : transData,
            colHeaders : globalHeaders,
            columns : globalColumns,
            rowHeaders: true,
            cells : function(row, col, prop) {
                var cellProperties = {};
                if (prop == 'TOTAL_TUES') {
                    cellProperties.readOnly = true;
                } else {
                    cellProperties.readOnly = false;
                }
                
                var cellProperties = {};
               
                if(col==1 || col==2 || col==3 || col==4 || col==5 || col==6 || col==7 || col==8 || col==9 || col==10 ){
                    cellProperties.readOnly = true;
                }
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

                    
                    
                    
                    
                    
                        


                   var objc=$scope.cureobj[rownum];
                   if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' || 
                           change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' ||
                           change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' 
                               || change[0][1] == 'ri40' || change[0][1] == 'ri40' ||   change[0][1] == 'flexi20'  ||  change[0][1] == 'flexi40'
                                   ||  change[0][1] == 'im5120'  ||  change[0][1] == 'im5140') {  
                    if( objc[change[0][1]] < change[0][3]){
                        logger.logError(" Enter value less than allocated "+change[0][1].toUpperCase());
                        
                        transLoadingHandson.setDataAtRowProp(rownum,  change[0][1], change[0][2],'loadData');
                        return false;
                    }
                   }
                   
                   
                
                    
                    
                    if (change[0][1] == 'm20' || change[0][1] == 'm40' || change[0][1] == 'm45' || change[0][1] == 'd20' ||
                            change[0][1] == 'd40' || change[0][1] == 'd45' || change[0][1] == 'r20' || change[0][1] == 'r40' 
                                || change[0][1] == 'oog20' || change[0][1] == 'oog40' || change[0][1] == 'ri20' || change[0][1] == 'ri40' || 
                                change[0][1] == 'oogsl' ||  change[0][1] == 'flexi20'  ||  change[0][1] == 'flexi40'
                                    ||  change[0][1] == 'im5120'  ||  change[0][1] == 'im5140') {
                        
                        $scope.calculationdata=transLoadingHandson.getData();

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

                            a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) +
                            2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 
                            2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 
                            1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 
                            1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) +
                            1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(oogsl)) ? 0 : parseInt(oogsl))+ 
                            2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40))+1 * (isNaN(parseInt(flexi20)) ? 0 : parseInt(flexi20))+ 
                            2 * (isNaN(parseInt(flexi40)) ? 0 : parseInt(flexi40))+1 * (isNaN(parseInt(im5120)) ? 0 : parseInt(im5120))+ 
                            2 * (isNaN(parseInt(im5140)) ? 0 : parseInt(im5140));
                            transLoadingHandson.setDataAtRowProp(rownum, 'totalTues', a,'loadData')
                        }

                    }
                }

            }

        });
        $scope.saveData = function(transhipmentCyfoForm) {
            
            if (new validationService().checkFormValidity($scope.transhipmentCyfoForm)) {
                $scope.assigntransLoading();
            } else {
                toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.transhipmentCyfoForm.$validationSummary), 5500, 'trustedHtml');
            }
        };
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

            });
        }
        
        
        $scope.assigntransLoading = function(){
            
            $('#assignvoyage').attr('disabled',true);
            
            var isValid=true;
            var warningMsg = "";
     
            var selectedList = $filter('filter')(transLoadingHandson.getData(), {
                select : true
            });
            if (selectedList == '') {
                warningMsg += "<li>Please Select Any One Transhipment for Assigning By enabling check box</li>";
                isValid = false;

            }else{
          
                
                
                if($stateParams.pol.indexOf(",")!=-1){
                    pol=$stateParams.pol.split(",").join("','");
                    
                    var polseqlise = $filter('filter')($scope.polSeqList, {
                        id : $scope.transhipmentLoading.polSequence
                    });
                    if(polseqlise!=undefined && polseqlise.length>0){
                        pol= polseqlise[0].pol;
                    }
                   
                }
                
                
            }
            
            if (isValid) {
                
             
                
                if($scope.transhipmentLoading.voyageId=='ITT'){
                    $scope.transhipmentLoading.pol=$scope.transhipmentLoading.polSequence;
                    $scope.transhipmentLoading.pod=$scope.transhipmentLoading.podSequence;
                    
                    
                    if(isValid){
                      
                        $scope.transhipmentLoading.polSequence=0;
                        $scope.transhipmentLoading.podSequence=0;
                    }
                    
                }else{
                    $scope.transhipmentLoading.pol=$stateParams.pol;
                    $scope.transhipmentLoading.pod=$stateParams.pod;
                    
                    if($stateParams.pol.indexOf(",")!=-1){
                        pol=$stateParams.pol.split(",").join("','");
                        
                        var polseqlise = $filter('filter')($scope.polSeqList, {
                            id : $scope.transhipmentLoading.polSequence
                        });
                        if(polseqlise!=undefined && polseqlise.length>0){
                        $scope.transhipmentLoading.pol= polseqlise[0].pol;
                        }
                    }
                   
                    
                  if(Number($scope.transhipmentLoading.polSequence)>=Number($scope.transhipmentLoading.podSequence)){
                        warningMsg += "<li> Please select pod sequence should be greater then pol sequence  </li>";
                        isValid = false;
                    }
                  

                  angular.forEach(transLoadingHandson.getData(), function(bean, idx) {
                      if (pol == 'AEJE1' || pol == 'AEJE2' || pol == 'AEJE3') {
                          var rowidx = idx + 1;
                          if (bean.select == true && (bean.stack == '' || bean.stack == null || bean.stack == undefined)) {
                              warningMsg += "<li>Row  " + rowidx + ":Please   select stack! </li>";
                              isValid = false;
                          } else if (bean.select == true && $scope.stackList.indexOf(bean.stack) == -1) {

                              warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " Stack is wrong. please select correct stack ! </li>";
                              isValid = false;

                          } else if (bean.select == true && (bean.oog20 >0 || bean.oog40 >0) && bean.oogsl <1 && bean.specialrate != "Nil Slot Loss" && bean.specialrate != "DAMAGED UNIT" && bean.specialrate!='REEFER+OOG' ) {
                              warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " Please enter slot loss for oog type! </li>";
                              isValid = false;
                          } else if (bean.select == true && bean.di20 >0 && bean.di20 >bean.d20 ) {
                              warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " D20 & Di20 values mismatched! </li>";
                              isValid = false;
                          } else if (bean.select == true && bean.di40 >0 && bean.di40 >bean.d40 ) {
                              warningMsg += "<li>Row  " + rowidx + ": " + bean.stack + " D40 & Di40 values mismatched! </li>";
                              isValid = false;
                          }
                      }

                  });
                  
                }
             
             /**/
               
                
                if (isValid) {
                    if($scope.transhipmentLoading.voyageId=='ITT'){
                        $scope.obj = {
                                vessel : $scope.transhipmentLoading.vesselId,
                                voyage :$scope.transhipmentLoading.voyageId,
                                polSequence : $scope.transhipmentLoading.polSequence,
                                podSequence : $scope.transhipmentLoading.podSequence,
                                pol : $scope.transhipmentLoading.pol,
                                pod :  $scope.transhipmentLoading.pod
                            };
                    }else{
                        $scope.obj = {
                                vessel : $scope.transhipmentLoading.vesselId,
                                voyage :$scope.transhipmentLoading.voyageId,
                                polSequence : $scope.transhipmentLoading.polSequence,
                                podSequence : $scope.transhipmentLoading.podSequence,
                                pol : $scope.transhipmentLoading.polSequence+'-'+$stateParams.pol,
                                pod : $scope.transhipmentLoading.podSequence+'-'+$stateParams.pod,
                                shipType : $stateParams.shipType
                            };
                    }
                  
                    
                var objWholeData = {
                        'transbean' : $scope.obj,
                        'transSummaryBean' : selectedList,

                    };
                console.log(objWholeData);
                
                var myURL = 'app/transCyfo/insert';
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
                   
                   
                        if(data.success ==true){
                            $('#assignvoyage').attr('disabled',false);
                            logger.logSuccess("Vessel and Voyage are assigned successfully !");
                            if(data.transSummaryBean ==undefined || data.transSummaryBean == null || data.transSummaryBean.length=='null' || data.transSummaryBean.length ==0){
                                $location.path("/home/dashboard");   
                            }else{
                                sharedProperties.setObject(data);
                                //logger.logSuccess("Vessel and Voyage are assigned successfully !");
                                $state.go('app.operations.loading.transcyfo-container');
                            }
                        }else{
                            $('#assignvoyage').attr('disabled',false);
                            logger.logError(data.message);
                        }
                        
                      
                        
                }).error(function(data) {

                });
              
                }else {
                    logger.logError("\n" + warningMsg);
                    isValid = true;
                    $('#assignvoyage').attr('disabled',false);
                }
            } else {
                logger.logError("\n" + warningMsg);
                isValid = true;
                $('#assignvoyage').attr('disabled',false);
            }
            
            
        }
      
        $scope.cancel = function() {
            $location.path("/home/dashboard")
        };

    }
    ;



    
});

app.controller('transCyfoContainerCtrl', function($scope, $rootScope,sharedProperties,validationService,toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    
    $scope.loading= sharedProperties.getObject();
    console.log($scope.loading);
    $scope.addindex=-1
    $scope.transhipdata=[];
    $scope.obj={
            transSummaryBean:$scope.loading.transSummaryBean

    }
    $scope.getSlotData = function(loading) {
        $http.post('app/transCyfo/container',$scope.obj).success(function(data) {
            console.log("data");
            console.log(data);
            if(data.transhipmentLoading!=undefined && data.transhipmentLoading!=null 
                    && data.transhipmentLoading!='null' && data.transhipmentLoading !='' && data.transhipmentLoading.length>0){
                $scope.transhipdata=data.transhipmentLoading;
            }else{            
              //  $location.path("/home/dashboard");
            }
            
           

        });
    };
    $scope.selectAll=false;
    $scope.checkAll=function(selectAll,trindex){
        angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
            row.select= $scope.transhipdata[trindex].selectAll;
            
        });
    }

        $scope.check=function(trindex){
            angular.forEach($scope.transhipdata[trindex].slotList, function(row, index) {
                if(!row.select){
                    $scope.transhipdata[trindex].selectAll=false;
                }
                
                
            });
        }
    $scope.opencontainer=function(index){
        if($scope.addindex==index){
            $scope.addindex=-1
        }else{
            $scope.addindex=index
        }
    }
    $scope.getSlotData($scope.loading);
    
    
    $scope.saveData=function(){
        $scope.addindex=-1
              var invalid=false
        $scope.obj={
                transhipmentLoading:$scope.transhipdata
        }
        angular.forEach($scope.transhipdata, function(bean, idx) {
        var containters=    parseInt(bean.teus20)+parseInt(bean.teus40);
        
        var obj = $filter('filter')(bean.slotList, {
            select : true
        });
        if(obj.length !=containters){
            logger.logError("Please select "+containters+" containers");
            invalid=true;
        }
        
        });
        
        if(!invalid){
            $http.post('app/transCyfo/insertSlotMsg',$scope.obj).success(function(data) {
                
                logger.logSuccess("Data save successfully !");
                $location.path("/home/dashboard");
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
     
    }
    
    $scope.cancel=function(){
        $location.path("/home/dashboard");
    }

    
    
});