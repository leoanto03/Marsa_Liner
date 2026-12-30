 
app.controller('tdrMloCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal,$state, $timeout, $location, $filter, utilsService) {
    $scope.podList = [];
    $scope.tdrReport = {
         voyage : '',
        vessel : '',
        pol : [],
        pol : '',
        port:'' ,
        portisocode:'',
        subSlot:''
         
    }
    
    
    $scope.resetValue = function() {
        $scope.tdrReport.vessel = '';
        $scope.tdrReport.port = '';
        $scope.tdrReport.voyage = '';
        $scope.tdrReport.portisocode = '';
        $scope.cleardata('txtPol');
        $scope.cleardata('port_id');
         $scope.cleardata('txtSubSLot');
                

    }
    
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }
    $scope.getPolOptionId = function(option) {
        return option.id;
    };
    $scope.getPortOptionId = function(option) {
        return option.id;
    };
    
    $scope.getslotOptionId = function(option) {
        return option.id;
    };
    
    //Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('app/cargoArrival/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    
    $scope.$watch('tdrReport.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            });
        }
    });
 
    
 $scope.clearData=function(obj){
        
        if(obj=='VESSEL'){
            $scope.tdrReport.vessel='';
            $('#vessel_id .selectivityId').click();
        }
        else if(obj=='VOYAGE'){
            $scope.tdrReport.voyage='';
            $('#voyage .selectivityId').click();
        }
        else if(obj=='POD ISO CODE'){
            $scope.tdrReport.portisocode='';
            $('#portisocode_id .selectivityId').click();
        }   else if(obj=='POD'){
            $scope.tdrReport.port='';
            $('#port_id .selectivityId').click();
        }

       
    }
    
    $scope.$watch('tdrReport.voyage', function(newValue, oldValue) {
        debugger;
        var voyageCodes= newValue;
        if (voyageCodes != "" && voyageCodes != undefined && voyageCodes != null) {
            var url = 'app/commonUtility/getPortByVoyage?voyageId=' + voyageCodes;
            $http.get(url).success(function(datas) {

                if (datas.portList.length > 0) {
                    $scope.polList = datas.portList;
                } else {
                    $scope.polList = [];
                    $scope.polList = 'Select';
                }

                $timeout(function() { // You might need this timeout to be
                    // sure its run after DOM render.
                    $("#txtPol").multiselect('destroy');
                    $("#txtPol").multiselect({
                        maxHeight : 200,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search',
                        onChange : function(element, checked) {

                            var polCodes = "";
                            if ($scope.tdrReport.pol.length > 0) {
                                console.log("$scope.tdrReport.voyage:::::::::::::");
                                console.log($scope.tdrReport.pol);
                                angular.forEach($scope.tdrReport.pol, function(item, key) {
                                    if (polCodes == "") {
                                        polCodes = item.text;
                                    } else {
                                        polCodes += "," + item.text;
                                    }
                                    $scope.tdrReport.pol = polCodes;
                                });
                            }
                            console.log($scope.tdrReport.pol);

                        }
                    });
                    $("#txtPol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                }, 2, false);
            }).error(function(datas) {
            });
        } else {
            debugger;
            $("#txtPol").multiselect('destroy');
            $("#txtPol").multiselect({
                maxHeight : 200,
            });
            $("#txtPol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }
        
        if (voyageCodes != "" && voyageCodes != undefined && voyageCodes != null) {
            
          $http.post('app/cargoArrival/port',voyageCodes).success(function(datas) {

                if (datas.portList.length > 0) {
                    $scope.portList = datas.portList;
                } else {
                    $scope.portList = [];
                    $scope.portList = 'Select';
                }

                $timeout(function() { // You might need this timeout to be
                    // sure its run after DOM render.
                    $("#port_id").multiselect('destroy');
                    $("#port_id").multiselect({
                        maxHeight : 200,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search',
                        onChange : function(element, checked) {

                            var portCodes = "";
                            if ($scope.tdrReport.port.length > 0) {
                                console.log("$scope.tdrReport.voyage:::::::::::::");
                                console.log($scope.tdrReport.port);
                                angular.forEach($scope.tdrReport.port, function(item, key) {
                                    if (portCodes == "") {
                                        portCodes = item.text;
                                    } else {
                                        portCodes += "," + item.text;
                                    }
                                    $scope.tdrReport.port = portCodes;
                                });
                            }
                            console.log($scope.tdrReport.port);

                        }
                    });
                    $("#port_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                }, 2, false);
            }).error(function(datas) {
            });
        } else {
            debugger;
            $("#port_id").multiselect('destroy');
            $("#port_id").multiselect({
                maxHeight : 200,
            });
            $("#port_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }
        
        
         });
    
    
    
         
         $scope.selectall = true;
         $scope.selectAll = function(value){
             for(var index in $scope.messageHeaderList){
                 console.log($scope.messageHeaderList[index])
                 var colum = $scope.messageHeaderList[index];
                 if(colum.isDefault == false){
                     if(value == true){
                         colum.visible = true;
                     }else{
                         colum.visible = false;
                     }
                 }
             }
                 
         }
       
    
    

    $scope.cancel = function() {
        $state.go('app.operations.vesselreport.cargoarrival');
    };
    
    
    $scope.SendMail = function(cargoArrival) {
        if (cargoArrival.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (cargoArrival.voyage === "") {
            logger.logError("Select Voyage!");
        }else{
        $http.post('app/csd/tdrmlo/sendMailJea', cargoArrival).success(function(response) {
            if (response.check) {
                logger.logSuccess('Mail sent Successfully..!');
            } else {
                logger.logError('Mail not sent');
            }
        }).error(function(result) {
            logger.logError("Error.Mail not sent");
        })
    }
    }
    
    $scope.view=function(cargoArrival){
        if (cargoArrival.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (cargoArrival.voyage === "") {
            logger.logError("Select Voyage!");
        } else if (cargoArrival.pol === ""){
            logger.logError("Select Pol !");
        }
        
        
        else{
        
        var vesselCopy=cargoArrival.vessel;
        var portCopy=cargoArrival.port;
        var polCopy=cargoArrival.pol;
        var voyageCopy=cargoArrival.voyage;
        
        $state.go('app.customerservice.tdrmlo.view',{vessel:vesselCopy,voyage:voyageCopy,port:portCopy,pol:polCopy});
        }
    }

    $scope.resetAll = function(){
        $('#vessel').find('.fa-remove').click();
        $('#voyage').find('.fa-remove').click();
        $('#port_id').find('.fa-remove').click();
    }
     $scope.SendMail = function(cargoArrival) {
        if (cargoArrival.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (cargoArrival.voyage === "") {
            logger.logError("Select Voyage!");
        }else{
        $http.post('app/csd/tdrmlo/sendMailJea', cargoArrival).success(function(response) {
            if (response.check) {
                logger.logSuccess('Mail sent Successfully..!');
            } else {
                logger.logError('Mail not sent');
            }
        }).error(function(result) {
            logger.logError("Error.Mail not sent");
        })
    }
    }


});
app.controller('tdrMloViewCtrl', function($scope, $rootScope, $http, logger, $state , $log, ngDialog, $modal, $timeout, $location, $filter, utilsService) {
    $scope.tdrMloviewdata={
            vessel:'',
            voyage:'',
            port:'',
            pol:'',
            saildate:'',
            portIsoCode:''
    };
    $scope.cargoArrivalReportBean={
            vesselCode:'',
            voyageWithDir:'',
            port:'',
            pol:'',
            saildate:'',
            rotationNo:'',
            nextVoyage:'',
            etaPort :''
    };
    
    $scope.tdrMloviewdata.vessel= $state.params.vessel;
    $scope.tdrMloviewdata.voyage=$state.params.voyage;
    $scope.tdrMloviewdata.port = $state.params.port;
    $scope.tdrMloviewdata.pol = $state.params.pol;
    
   
    $http.post('app/csd/tdrmlo/viewArrivalNotice', $scope.tdrMloviewdata).success(function(data) {
        console.log( data.iTdrDetails);
        console.log( data.itdrMloBean);
        console.log(data.mloemail);
      //  $scope.cargoArrivalReportBean = data.cargoArrivalReportBean;
      //  $scope.cargoAriivalReportBeanDtl =  data.lCargoAriivalReportBeanDtl;
        
        $scope.tdrDetailsbean = data.iTdrDetails;
        $scope.itdrMloBean =  data.itdrMloBean;
        
    });
    $('#etaDate').datetimepicker({
        format : 'DD/MM/YYYY',
       
    })
    
    $scope.checkAlert = function(rowData) {
        debugger;
        var mloemail = rowData.mloemail;
        if (mloemail == "" || mloemail == null) {
            logger.logError(" Email Id Is Not Available in system for "+rowData.mlo+" . Update in customer Email Module !");
        }
    }
    
    $scope.print = function(cargoObject,listiTdrDetails)
    {   
        console.log(cargoObject);
        var divContents = $("#tdrDetailsbeanNotice").html();
        var printWindow = window.open('', '', 'height=800,width=1024');
        printWindow.document.write('<html><head><style media="print">@page {size: landscape}</style><style>.width_5 {width: 5%; }.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;}.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 2px; padding-right: 2px;font-family: Arial, Helvetica, sans-serif;font-size: 8px; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 2px;padding-right: 2px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8px;  font-style: normal;  text-decoration: none;}</style>');
        printWindow.document.write('<table height="50px" border="1" cellpadding="0" cellspacing="0" width=100% ><tbody><tr> <td colspan="30" bgcolor=#ffd06e style="text-align: center;"><span class="bold"><font size="3">TDR NOTICE</font></span></td></tr><tr><td colspan="2" class="bold">Vessel</td><td colspan="2" class="normal">'+cargoObject.vesselCode+'</td><tr><td colspan="2" class="bold">Voyage</td><td colspan="2" class="normal">'+ cargoObject.voyage+'</td></tr><tr> <td colspan="2" class="bold">PORT(POL)</td> <td colspan="2" class="normal">'+ cargoObject.pol+'</td></tr></tr><tr> <td colspan="2" class="bold"> SAILING DATE</td><td colspan="2" class="normal">'+ cargoObject.saildate+'</td></tr><tr> <td colspan="2" class="bold">ROTATION_NO</td><td colspan="2" class="normal">'+ cargoObject.rotationNo+'</td></tr><tr> <td colspan="2" class="bold">Next Voyage</td><td colspan="2" class="normal">'+ cargoObject.nextVoyage+'</td></tr></tbody></table>');
        printWindow.document.write('</br>');
        printWindow.document.write('<table border="0" cellpadding="0" cellspacing="0" width=100% ><tbody><tr><td>');
        printWindow.document.write(divContents);
        printWindow.document.write('</td></tr></tbody></table>');  
        printWindow.document.close();
     
        printWindow.print();
    }
    
    $scope.bulkMail=function(cargoObject,listiTdrDetails){
        
        cargoObject.saildate =$scope.itdrMloBean.saildate;
         cargoObject.saildatewithtime =$scope.itdrMloBean.saildatewithtime;
        cargoObject.arrivaldate = $scope.itdrMloBean.arrivaldate;
        cargoObject.berthdate = $scope.itdrMloBean.berthdate;
        cargoObject.pol =$scope.itdrMloBean.pol;
        cargoObject.port =$scope.itdrMloBean.port;
        cargoObject.pod =$scope.itdrMloBean.pod;
        
        //$('#saildate').find(':text').val();  
        
        
        var jsonData ={
                'vessel' :cargoObject.vesselCode,
                'voyage' : cargoObject.voyage,
                'voyageWithDir' :cargoObject.voyageWithDir,
                'port' : cargoObject.port,
                 'pol' : cargoObject.pol,
                  'pod' : cargoObject.pod,
                'saildate' : cargoObject.saildate,
                'saildatewithtime' : cargoObject.saildatewithtime,
                'arrivaldate' : cargoObject.arrivaldate,
                'berthdate' : cargoObject.berthdate,
                'rotationNo' :cargoObject.rotationNo,
                'nextVoyage' :cargoObject.nextVoyage,
                'etaPort' : cargoObject.etaPort,
                 'iTdrDetails' :listiTdrDetails,
                
        }
        $http.post('app/csd/tdrmlo/mail', jsonData).success(function(result) {
            console.log(result);
            if (result.check) {
                logger.logSuccess("Mail Sent successfully!");
                $state.go('app.customerservice.tdrmlo');
             } else {
                 logger.logError("Mail Not Sent!");
             }
         }).error(function(data) {
             console.log("data" + data);
         });
       
    }
    
    $scope.cancel = function() {
        $state.go('app.customerservice.tdrmlo');
    };
 
    $scope.loadSubList = function(index,tmpObj){
        var obj = {
                book_dtl_id : angular.copy(tmpObj.loadingid),
                mlo:angular.copy(tmpObj.mlo),
                mloShortName:angular.copy(tmpObj.mloShortName),
                blno:angular.copy(tmpObj.blno),
                pol:angular.copy(tmpObj.pol),
                fpod:angular.copy(tmpObj.fpod),
                slot:angular.copy(tmpObj.slot),
                subSlot:angular.copy(tmpObj.subSlot),
                m20 : 0,
                m40 :0,
                m45:0,
                d20:0,
                d40:0,
                d45:0,
                r20:0,
                r40:0,
                oog20:0,
                oog40:0,
                ri20:0,
                ri40:0,
                imco20:0,
                imco40:0,
                flexi20:0,
                flexi40:0,
                slotloss:0,
                teus:0,
                check : false,
                check1 : false,
                wonocheck : false,
                remarks: '',
                stack : angular.copy(tmpObj.stack),
                special : angular.copy(tmpObj.special),
                mloemail : '',
                tdremail:'',
                copy : true,
                original : false,
        }
        tmpObj.copy=true;
        tmpObj.original=true;
        $scope.tdrDetailsbean.splice(index+1,0,obj);
    }

});

