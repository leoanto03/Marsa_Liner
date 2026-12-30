
/**
 * Swap Accounting Add Page Starts...............
 */
app.controller('jvSwapAddCtrl', function($scope, $window, $rootScope, $location, $http, toaster,logger, $log, ngDialog, $modal,$state,sharedProperties, utilsService,ListService,$timeout,validationService) {

    $scope.customerList = [];
    $scope.payerList = [];
    $scope.voyageList = [];
    $scope.swapVoyageList =[];
    $scope.swapPortList=[];
    $scope.swapSlotList=[];

   $scope.getDropdownData = function(){
        $scope.dataList = ListService.getCustomerList();
        $scope.dataList.then(function(customerLists){
            $scope.customerList = customerLists;
        });

        $scope.dataList = ListService.getPayerList();
        $scope.dataList.then(function(payerLists){
            $scope.payerList = payerLists;
        });

        $scope.dataList = ListService.getVoyageList();
        $scope.dataList.then(function(voyageLists){
            $scope.voyageList = voyageLists;
        });

        $scope.dataList = ListService.getSwapVoyageList();
        $scope.dataList.then(function(swapVoyageLists){
            $scope.swapVoyageList = swapVoyageLists;
        });

        $scope.dataList = ListService.getSwapPortList();
        $scope.dataList.then(function(swapPortLists){
            $scope.swapPortList = swapPortLists;
        });

        $scope.dataList = ListService.getSwapSlotList();
        $scope.dataList.then(function(swapSlotLists){
            $scope.swapSlotList = swapSlotLists;
        });

    }
   $scope.getDropdownData();
   
    $scope.swapAccount = {
            swapCode : '',
            swapDate : '',
            customerName : '',
            customerCode:'',
            payerCode : '',
            payerName :'',
            currencyCode:'',
            currencyName:'',
            exRate:'',
            voyageCode:'',
            voyageName:'',
            jvSwapDetail:[]
        };

    $scope.isEdit = false;

    $scope.onCustomerChange =function(customerCode){
        debugger;

        angular.forEach($scope.customerList, function(index) {
            debugger;
           if(index.customerCode == customerCode){
               $scope.swapAccount.customerCode = index.customerCode;
               $scope.swapAccount.customerName = index.customerName;
               $scope.swapAccount.currencyCode = index.currencyCode;
               $scope.swapAccount.exRate = index.exRate;

               $("#cmbpayerName option").each(function() {
                   var $th = $(this);
                   if($th.text() == index.payerName){
                       $("#cmbpayerName").val($th.val());
                       $scope.swapAccount.payerCode = index.payerCode;
                       return false;
                   }
               });
           }
        });

        var voyage = $scope.swapAccount.voyageCode;
        var customer = customerCode;

        if(voyage != '' && voyage != undefined){
            debugger;
            $http.get('app/jvSwapAcc/getBlNoList?customerCode=' +customer+ '&voyage=' +voyage+ '&pol=select&pod=select&slot=select').success(function(datas) {
                $scope.swapBlList = datas;
                }).error(function(datas) {
            });
        }

    };

    $scope.onPayerChange =function(payer){
        debugger;
        console.log("payer  :::::::::::   ");
        console.log(payer);
        $scope.swapAccount.payerCode = payer.payerCode;
        $scope.swapAccount.payerName = payer.payerName;


    }

    $scope.onVoyageChange =function(voyageCode){
        debugger;

        angular.forEach($scope.voyageList, function(index) {
            debugger;
           if(index.voyageCode == voyageCode){
               $scope.swapAccount.voyageCode = index.voyageCode;
               $scope.swapAccount.swapCode = index.swapCode;

           }
        });

        var voyage = voyageCode;
        var customer = $scope.swapAccount.customerCode;

        if(customer != '' && customer != undefined){
            debugger;
            $http.get('app/jvSwapAcc/getBlNoList?customerCode=' +customer+ '&voyage=' +voyage+ '&pol=select&pod=select&slot=select').success(function(datas) {
                console.log("BL List ::::::::::: >>>>>>>>>>>>>");
                console.log(datas);
                $scope.swapBlList = datas;
                }).error(function(datas) {
            });
        }

    };

    /*To Load Default detail row on Add.................*/

    $scope.loadDetailTable = function() {
        var swapRowDtlTbl = {};
        swapRowDtlTbl.DetailList = [{
            /*First Row......*/
            swapSelect : '',
            swapDtlCode :'',
            swapVoyage :'',
            swapPol :'',
            swapPod :'',
            swapSlot :'',
            swapBlno :'',
            swapVolume :'',
            swapWeight :'',
            swapD20 :'',
            swapD40 :'',
            swapM20 :'',
            swapM40 :'',
            swapTotal :'',
            swapActualWeight :'',
            swapDiffWeight :'',
            swapDifference :'',
            swapLaden :'',
            swapEmpty :'',
            swapAmt :'',
            swapEmptyRate :'',
            swapLadenRate :'',
            swapLocalAmt:'',

            /*Second Row......*/
            ssfSelect : '',
            ssfDtlCode :'',
            ssfVoyage :'',
            ssfPol :'',
            ssfPod :'',
            ssfSlot :'',
            ssfBlno :'',
            ssfVolume :'',
            ssfWeight :'',
            ssfD20 :'',
            ssfD40 :'',
            ssfM20 :'',
            ssfM40 :'',
            ssfTotal :'',
            ssfActualWeight :'',
            ssfDiffWeight :'',
            ssfDifference :'',
            ssfLaden :'',
            ssfEmpty :'',
            ssfAmt :'',
            ssfEmptyRate :'',
            ssfLadenRate :'',
            ssfLocalAmt:''

        } ];

        $scope.swapAccount.jvSwapDetail.push(swapRowDtlTbl);

    }

    $scope.loadDetailTable();


    /*Add new Detail Row....................*/

    $scope.addRow = function(tables) {
        var swapRowDtlTbl = {

            /*First Row......*/
            swapSelect : '',
            swapDtlCode : '',
            swapVoyage :'',
            swapPol :'',
            swapPod :'',
            swapSlot :'',
            swapSlotName :'',
            swapBlno :'',
            swapVolume :'',
            swapWeight :'',
            swapD20 :'',
            swapD40 :'',
            swapM20 :'',
            swapM40 :'',
            swapTotal :'',
            swapActualWeight :'',
            swapDiffWeight :'',
            swapDifference :'',
            swapLaden :'',
            swapEmpty :'',
            swapAmt :'',
            swapEmptyRate :'',
            swapLadenRate :'',
            swapLocalAmt:'',

            /*Second Row......*/
            ssfSelect : '',
            ssfDtlCode : '',
            ssfVoyage :'',
            ssfPol :'',
            ssfPod :'',
            ssfSlot :'',
            ssfSlotName :'',
            ssfBlno :'',
            ssfVolume :'',
            ssfWeight :'',
            ssfD20 :'',
            ssfD40 :'',
            ssfM20 :'',
            ssfM40 :'',
            ssfTotal :'',
            ssfActualWeight :'',
            ssfDiffWeight :'',
            ssfDifference :'',
            ssfLaden :'',
            ssfEmpty :'',
            ssfAmt :'',
            ssfEmptyRate :'',
            ssfLadenRate :'',
            ssfLocalAmt:''

        };
        tables.DetailList.push(swapRowDtlTbl);
    };


    /*Delete Detail Row....................*/

    $scope.removeRow = function(table) {
        debugger;
        console.log(table);
        $scope.tablerow = [];
        angular.forEach(table.DetailList, function(row, index) {
            debugger;
            var check = row.swapSelect;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
            console.log($scope.tablerow);
        });
        table.DetailList = $scope.tablerow;
    };

    $('#swapDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.swapAccount.swapDate = today;


    $scope.getVolumeAndWeight = function(index,text,data,formdata,slotObj){
        var swapvoyage="",pol="",pod="",slotName="",slotCode="",ssfVoyage="",swapDeclaration="";
        debugger;
        if(formdata != undefined && data != undefined && formdata != "" && data != ""){

            swapvoyage = data.DetailList[index].swapVoyage;
            ssfVoyage = formdata.voyageCode;
            swapDeclaration = formdata.swapCode;

            if(text == "swap"){
                pol = data.DetailList[index].swapPol;
                pod = data.DetailList[index].swapPod;
                slotName = data.DetailList[index].swapSlotName;
                slotCode = data.DetailList[index].swapSlot;
                $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapSlotName = slotName;
                $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapSlot = slotCode;

            }else{
                pol = data.DetailList[index].ssfPol;
                pod = data.DetailList[index].ssfPod;
                slotName = data.DetailList[index].ssfSlotName;
                slotCode = data.DetailList[index].ssfSlot;
                $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfSlotName = slotName;
                $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfSlot = slotCode;
                $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfVoyage = ssfVoyage;
            }


            if(pol != "" && pod != "" && swapvoyage != "" && ssfVoyage != ""){
                $http.post('app/jvSwapAcc/getVolumeAndWeight?ssfVoyage=' + ssfVoyage + '&swapVoyage=' + swapvoyage+ '&pol=' + pol+ '&pod=' + pod+ '&slotCode=' + slotCode+ '&swapDeclaration=' + swapDeclaration).success(function(datas) {
                    var volData = datas;
                    if(volData[0] != [] && volData[0] != undefined){
                        if(text == "swap"){
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapVolume = volData[0].swapVolume;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapWeight = volData[0].swapWeight;
                        }else{
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfVolume = volData[0].swapVolume;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfWeight = volData[0].swapWeight;
                        }
                    }else{
                        if(text == "swap"){
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapVolume = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapWeight = 0;
                        }else{
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfVolume = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfWeight = 0;
                        }
                    }
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please Select SwapVoyage,POL and POD");
            }

        }
        console.log(swapvoyage+" : "+pol+" : "+pod+" : "+slotCode+" : "+ssfVoyage+" : "+swapDeclaration);

    };

    $scope.getActualWeight =function(index,text,data,formdata){
        var blCode="",pol="",pod="",slot="",swapVoyage="",voyage="",exRate="",swapVol=0,ssfVol=0,swapWt=0,ssfWt=0;

            if(text == "swap"){
                blCode = data.DetailList[index].swapBlno;
                pol = data.DetailList[index].swapPol;
                pod = data.DetailList[index].swapPod;
                slot = data.DetailList[index].swapSlot;
                volume = data.DetailList[index].swapVolume;
                weight = data.DetailList[index].swapWeight;

            }else{
                blCode = data.DetailList[index].ssfBlno;
                pol = data.DetailList[index].ssfPol;
                pod = data.DetailList[index].ssfPod;
                slot = data.DetailList[index].ssfSlot;
                volume = data.DetailList[index].ssfVolume;
                weight = data.DetailList[index].ssfWeight;
            }

            voyage = $scope.swapAccount.voyageCode;
            swapVoyage = data.DetailList[index].swapVoyage
            if($scope.swapAccount.exRate == "")
                exRate =0;
            else
                exRate = $scope.swapAccount.exRate;

            if(pol != "" && pod != "" && swapVoyage != "" && slot!= "" && voyage != ""){
                $http.post('app/jvSwapAcc/getActualWeight?blCode='+blCode+'&swapType='+text+'&voyage='+voyage+'&exRate='+exRate+'&pol='+pol+'&pod='+pod+'&slot='+slot+'&swapVoyage='+swapVoyage+'&volume='+volume+'&weight='+weight ).success(function(datas) {
                    var wtData = datas;
                    debugger;
                    if(wtData[0] != [] && wtData[0] != undefined){
                        if(text == "swap"){
                            diffVol = Math.abs(wtData[0].swapTotal - $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapVolume);
                            diffWeight = Math.abs(wtData[0].swapActualWeight - $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapWeight);
                            var usdamt = diffVol * wtData[0].swapLadenRate;
                            var localamt = usdamt * exRate;

                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapD20 = wtData[0].swapD20;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapD40 = wtData[0].swapD40;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapM20 = wtData[0].swapM20;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapM40 = wtData[0].swapM40;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapTotal = wtData[0].swapTotal;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapActualWeight = wtData[0].swapActualWeight;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapDiffWeight = diffWeight;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapDifference = diffVol;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapLaden = diffVol;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapLadenRate = wtData[0].swapLadenRate;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapEmptyRate = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapEmpty =0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapLocalAmt = localamt;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapAmt = usdamt;

                        }else{

                            diffVol = Math.abs(wtData[0].ssfTotal - $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfVolume);
                            diffWeight = Math.abs(wtData[0].ssfActualWeight - $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfWeight);
                            var usdamt = diffVol * wtData[0].ssfLadenRate;
                            var localamt = usdamt * exRate;

                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfD20 = wtData[0].ssfD20;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfD40 = wtData[0].ssfD40;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfM20 = wtData[0].ssfM20;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfM40 = wtData[0].ssfM40;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfTotal = wtData[0].ssfTotal;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfActualWeight = wtData[0].ssfActualWeight;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfDiffWeight = diffWeight;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfDifference = diffVol;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfLaden = diffVol;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfLadenRate = wtData[0].ssfLadenRate;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfEmptyRate = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfEmpty =0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfLocalAmt = localamt;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfAmt = usdamt;

                        }
                    }else{
                        if(text == "swap"){
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapD20 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapD40 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapM20 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapM40 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapTotal = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapActualWeight = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapDiffWeight = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapDifference = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapLaden = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapLadenRate = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapEmptyRate = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapEmpty =0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapLocalAmt = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapAmt = 0;

                        }else{

                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfD20 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfD40 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfM20 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfM40 = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfTotal = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfActualWeight = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfDiffWeight = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfDifference = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfLaden = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfLadenRate = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfEmptyRate = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfEmpty =0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfLocalAmt = 0;
                            $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfAmt = 0;

                        }
                    }

                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please Select SwapVoyage,POL,POD and Slot");
            }

    };

    $scope.checkPortValidation = function(index,type,dtlData){
        var pol,pod,swapVoyage,ssfVoyage,slotCode,swapDeclaration;
        debugger;
        ssfVoyage = $scope.swapAccount.voyageCode;
        swapDeclaration = $scope.swapAccount.swapCode;
        if(type == "swap"){
            pol = dtlData.DetailList[index].swapPol;
            pod = dtlData.DetailList[index].swapPod;
            swapVoyage = dtlData.DetailList[index].swapVoyage;
            slotCode = dtlData.DetailList[index].swapSlot

        }else{
            pol = dtlData.DetailList[index].ssfPol;
            pod = dtlData.DetailList[index].ssfPod;
            slotCode = dtlData.DetailList[index].ssfSlot
        }

        if(pol == pod){
            logger.logError("Select Different POL and POD");
        }

        if(pol != "" && pod != "" && swapVoyage != "" && ssfVoyage != "" && slotCode != ""){
            $http.post('app/jvSwapAcc/getVolumeAndWeight?ssfVoyage=' + ssfVoyage + '&swapVoyage=' + swapVoyage+ '&pol=' + pol+ '&pod=' + pod+ '&slotCode=' + slotCode+ '&swapDeclaration=' + swapDeclaration).success(function(datas) {
                var volData = datas;
                if(volData[0] != [] && volData[0] != undefined){
                    if(type == "swap"){
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapVolume = volData[0].swapVolume;
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapWeight = volData[0].swapWeight;
                    }else{
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfVolume = volData[0].swapVolume;
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfWeight = volData[0].swapWeight;
                    }
                }else{
                    if(type == "swap"){
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapVolume = 0;
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].swapWeight = 0;
                    }else{
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfVolume = 0;
                        $scope.swapAccount.jvSwapDetail[0].DetailList[index].ssfWeight = 0;
                    }
                }

            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
        }
    };

    $scope.onSubmit = function(jvSwapAcctForm) {
        debugger;
        console.log(" $scope.swapAccount :::::::::::  ");
        console.log($scope.swapAccount);
            if($scope.swapAccount.customerCode != "" && $scope.swapAccount.voyageCode != ""){
                var dtlData = $scope.swapAccount.jvSwapDetail[0].DetailList[0];
                if(dtlData.swapVoyage != "" && dtlData.swapPol != "" && dtlData.swapPod != "" && dtlData.swapSlot != "" && dtlData.swapBlno != ""){
                    if(dtlData.ssfPol != "" && dtlData.ssfPod != "" && dtlData.ssfSlot != "" && dtlData.ssfBlno != "")
                        $scope.save(jvSwapAcctForm);
                    else
                        logger.logError("Please Select SsfVoyage,SsfPOL,SsfPOD,SsfSLOT and SsfBL_NO");
                }
                else
                    logger.logError("Please Select SwapVoyage,SwapPOL,SwapPOD,SwapSLOT and SwapBL_NO");
            }
            else
                logger.logError("Please Select Customer and Voyage");
        
    };

    $scope.save = function(jvSwapAcctForm) {
        //$scope.swapAccount.swapDate =ListService.getDateInDDMMYYYY($scope.swapAccount.swapDate);
        if (new validationService().checkFormValidity(jvSwapAcctForm)) {
        if($scope.isEdit==false){

            $http.post('app/jvSwapAcc/save',  $scope.swapAccount).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Created successfully!");

                    $location.path("/transaction/jvaccounts/jvswapping/list");
                }else{
                    logger.logError("Unable to Save");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
        else{

            $http.post('app/jvSwapAcc/update', $scope.swapAccount).success(function(result) {
                console.log("::::::::::::  result    :::::::::::   "+result);
                if (result) {
                    logger.logSuccess("Updated successfully!");
                    $location.path("/transaction/jvaccounts/jvswapping/list");
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });


        }
        }else {
            toaster.pop('error', "Please fill the required fields",logger.getErrorHtmlNew(jvSwapAcctForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.cancel = function() {
        $location.path("/transaction/jvaccounts/jvswapping/list");
    };


    /*
     *
     * Edit Functionality
     * */

    $scope.loadEditData = function() {
        console.log("swapPortList  :::::::::::::::;;;;;;;  ");
        console.log($scope.swapPortList);

        var swapCode = $location.search().swapCode;

        console.log('sssssssssssss:::::::::::::::::');
        console.log(swapCode);

        if (swapCode != undefined) {
            var formData=new FormData();
            formData.append("swapCode", swapCode);

           $http.get('app/jvSwapAcc/getSwapDataForEdit?swapCode=' + swapCode).success(function(data) {
                debugger;

                console.log('Edit Data:::::::::::::::::');
                console.log(data);

                var customer = data.customerCode;
                var voyage = data.voyageCode;

                if(customer != '' && customer != undefined){
                    debugger;
                    $http.get('app/jvSwapAcc/getBlNoList?customerCode=' +customer+ '&voyage=' +voyage+ '&pol=select&pod=select&slot=select').success(function(datas) {
                        console.log("BL List ::::::::::: >>>>>>>>>>>>>");
                        console.log(datas);
                        $scope.swapBlList = datas;
                        }).error(function(datas) {
                    });
                }

                $timeout(function() {
                    console.log("calling time out..........");
                    $scope.swapAccount = data;
                    //$scope.swapAccount.swapDate = ListService.getDateInDDMMYYYY(data.swapDate);
                    $scope.swapAccount.swapDate = data.swapDate;

                }, 300);

               // $scope.swapAccount.swapDate = new Date($scope.swapAccount.swapDate);
            }).error(function(data) {
                logger.logError("Unable to Get Data");
            });
            $scope.isEdit = true;

        } else {
            $scope.isEdit = false;
        }
    };

    debugger;

    if($scope.swapVoyageList !=undefined && $scope.swapPortList !=undefined && $scope.swapSlotList !=undefined &&
            $scope.swapVoyageList !=[]  && $scope.swapPortList !=[] && $scope.swapSlotList !=[])
    {
        $scope.loadEditData();
    }


 });


/*
 * Common Service for List
 *
 * */

app.service("ListService",function($http,$q){
    var customerList="";
    debugger;
    this.getCustomerList = function(){
        customerList = $q.defer();
        $http.get('app/jvSwapAcc/getCustomerList').success(function(data) {

            console.log(" Customer  ---------    data" );
            console.log(data);
            customerList.resolve(data);

        }).error(function(data) {

            customerList.reject("Failed to get Customer List");

        });
        return customerList.promise;
    }

    this.getPayerList = function(){
        var payerList = "";
        if(customerList != undefined)
            payerList = customerList;
        else
            payerList ="";

        return payerList.promise;
    }

    this.getVoyageList = function(){
        var voyageList = $q.defer();
        $http.get('app/jvSwapAcc/getVoyageList').success(function(data) {
            voyageList.resolve(data);

        }).error(function(data) {

            voyageList.reject("Failed to get Voyage Vessel List");

        });
        return voyageList.promise;
    }

    this.getSwapVoyageList = function() {
        var swapvoyageList = $q.defer();
        $http.get('app/jvSwapAcc/getSwapVoyageList').success(function(data) {
            swapvoyageList.resolve(data);
        }).
        error(function(data) {
            swapvoyageList.reject("Failed to get Voyage List");
        });
        return swapvoyageList.promise;
    }

    this.getSwapSlotList = function() {
        var swapslotList = $q.defer();
        $http.get('app/jvSwapAcc/getSwapSlotList').success(function(data) {
            swapslotList.resolve(data);
        }).
        error(function(data) {
            swapslotList.reject("Failed to get Slot List");
        });
        return swapslotList.promise;
    }

    this.getSwapPortList = function() {
        var swapportList = $q.defer();
        $http.get('app/jvSwapAcc/getSwapPortList').success(function(data) {
            swapportList.resolve(data);
        }).
        error(function(data) {
            swapportList.reject("Failed to get Port List");
        });
        return swapportList.promise;
    }

    this.getDateInDDMMYYYY=function convert(str) {
        var date = new Date(str),
            mnth = ("0" + (date.getMonth()+1)).slice(-2),
            day  = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("/");
    }


   /* this.getDateInDDMMYYYY=function convertDt(str) {
        console.log("Date Vale ::::::::::;  "+str);
        var date ="";
        if(str=="" || str == undefined)
            date = new Date();
        else
            date = new Date(str);

          var mnth = ("0" + (date.getMonth()+1)).slice(-2),
            day  = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("-");
    }*/
});