 
app.controller('cargoArrivalCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal,$state, $timeout, $location, $filter, utilsService) {
    $scope.podList = [];
    $scope.cargoArrival = {
         voyage : '',
        vessel : '',
        pol : [],
        pol : '',
        port:'' ,
        portisocode:'',
        subSlot:''
         
    }
    
    
    $scope.resetValue = function() {
        $scope.cargoArrival.vessel = '';
        $scope.cargoArrival.port = '';
        $scope.cargoArrival.voyage = '';
        $scope.cargoArrival.portisocode = '';
        $scope.cleardata('txtPol');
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
    
    $scope.getslotOptionId = function(option) {
        return option.id;
    };
    
    //Get Vessel dropDown
    var formCode = $('#form_code_id').val();
    $http.post('app/cargoArrival/vessel', formCode).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    
    $scope.$watch('cargoArrival.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            });
        }
    });
 
    
 $scope.clearData=function(obj){
        
        if(obj=='VESSEL'){
            $scope.cargoArrival.vessel='';
            $('#vessel_id .selectivityId').click();
        }
        else if(obj=='VOYAGE'){
            $scope.cargoArrival.voyage='';
            $('#voyage .selectivityId').click();
        }
        else if(obj=='POD ISO CODE'){
            $scope.cargoArrival.portisocode='';
            $('#portisocode_id .selectivityId').click();
        }   else if(obj=='POD'){
            $scope.cargoArrival.port='';
            $('#port_id .selectivityId').click();
        }

       
    }
    
    $scope.$watch('cargoArrival.voyage', function(newValue, oldValue) {
        debugger;
        var voyageCodes= newValue;
        if (voyageCodes != "" && voyageCodes != undefined && voyageCodes != null) {
            
            $http.post('app/cargoArrival/port',voyageCodes).success(function(datas) {
                $scope.portList = datas.portList;
                $scope.portIsoList = datas.portISOList;
            }).error(function(data) {

            });
           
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
                            if ($scope.cargoArrival.pol.length > 0) {
                                console.log("$scope.cargoArrival.voyage:::::::::::::");
                                console.log($scope.cargoArrival.pol);
                                angular.forEach($scope.cargoArrival.pol, function(item, key) {
                                    if (polCodes == "") {
                                        polCodes = item.text;
                                    } else {
                                        polCodes += "," + item.text;
                                    }
                                    $scope.cargoArrival.pol = polCodes;
                                });
                            }
                            console.log($scope.cargoArrival.pol);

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
            
            $http.get('app/commonUtility/getSubSLot').success(function(datas) {
                console.log("datas::::::::::::::::::::::::getList::::::::::");
                debugger;
                console.log(datas);
                $scope.subSlotList = datas;
                
            if (datas.length > 0) {
                $scope.subSlotList = datas;
            } else {
                $scope.subSlotList = [];
                $scope.subSlotList = 'Select';
            }

            $timeout(function() { // You might need this timeout to be
                // sure its run after DOM render.
                $("#txtSubSLot").multiselect('destroy');
                $("#txtSubSLot").multiselect({
                    maxHeight : 200,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search',
                    onChange : function(element, checked) {

                        var subSlotCodes = "";
                        if ($scope.cargoArrival.subSlot.length > 0) {
                            console.log("$scope.cargoArrival.voyage:::::::::::::");
                            console.log($scope.cargoArrival.subSlot);
                            angular.forEach($scope.cargoArrival.subSlot, function(item, key) {
                                if (subSlotCodes == "") {
                                    subSlotCodes = item.text;
                                } else {
                                    subSlotCodes += "," + item.text;
                                }
                                $scope.cargoArrival.subSlot = subSlotCodes;
                            });
                        }else{
                            $scope.cargoArrival.subSlot ="";
                        }
                        console.log($scope.cargoArrival.subSlot);

                    }
                });
                $("#txtSubSLot").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
            }, 2, false);
        }).error(function(datas) {
        });
    } else {
        debugger;
        $("#txtSubSLot").multiselect('destroy');
        $("#txtSubSLot").multiselect({
            maxHeight : 200,
        });
        $("#txtSubSLot").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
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
        $http.post('app/cargoArrival/sendMailJea', cargoArrival).success(function(response) {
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
        } else if (cargoArrival.port === "" && cargoArrival.portisocode=== ""){
            logger.logError("Select Either Pod or pod Iso Code  !");
        }
        else if (cargoArrival.port != "" && cargoArrival.portisocode!= "")  {
            logger.logError("Select Either Pod or pod Iso Code!");
        }
        
        else{
        
        var vesselCopy=cargoArrival.vessel;
        var portCopy=cargoArrival.port;
        var polCopy=cargoArrival.pol;
        var voyageCopy=cargoArrival.voyage;
        var portIsocodeCopy=cargoArrival.portisocode;
        $state.go('app.operations.vesselreport.cargoarrival.view',{vessel:vesselCopy,voyage:voyageCopy,port:portCopy,pol:polCopy,portIsoCode:portIsocodeCopy});
        }
    }

    $scope.resetAll = function(){
        $('#vessel').find('.fa-remove').click();
        $('#voyage').find('.fa-remove').click();
        $('#port_id').find('.fa-remove').click();
    }
    


});
app.controller('cargoArrivalViewCtrl', function($scope, $rootScope, $http, logger, $state , $log, ngDialog, $modal, $timeout, $location, $filter, utilsService) {
    $scope.cargoArrivalViewData={
            vessel:'',
            voyage:'',
            port:'',
            pol:'',
            portIsoCode:''
    };
    $scope.cargoArrivalReportBean={
            vesselCode:'',
            voyageWithDir:'',
            port:'',
            pol:'',
            eta:'',
            rotationNo:'',
            nextVoyage:'',
            etaPort :''
    };
    
    $scope.cargoArrivalViewData.vessel= $state.params.vessel;
    $scope.cargoArrivalViewData.voyage=$state.params.voyage;
    $scope.cargoArrivalViewData.port = $state.params.port;
    $scope.cargoArrivalViewData.pol = $state.params.pol;
    $scope.cargoArrivalViewData.portIsoCode = $state.params.portIsoCode;
   
    $http.post('app/cargoArrival/viewArrivalNotice', $scope.cargoArrivalViewData).success(function(data) {
        console.log( data.lCargoAriivalReportBeanDtl);
        console.log(data.mloemail);
        $scope.cargoArrivalReportBean = data.cargoArrivalReportBean;
        $scope.cargoAriivalReportBeanDtl =  data.lCargoAriivalReportBeanDtl;
        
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
        // after the tick has settled into the model
        $timeout(function() {
            $scope.buildPolGroups();
        }, 0, true);
    }

    // Footer send mode. BOOKING keeps one mail per booking, POL sends one mail
    // per loading port with every booking of that port in a single file.
    $scope.sendMode = 'BOOKING';
    $scope.polGroups = [];

    $scope.onSendModeChange = function() {
        $scope.buildPolGroups();
    }

    // Rolls the ticked rows up by POL so the recipients can be reviewed and
    // corrected in one place instead of row by row in the grid. Anything the
    // user already typed over a POL is kept when the summary is rebuilt.
    $scope.buildPolGroups = function() {

        if ($scope.sendMode != 'POL') {
            $scope.polGroups = [];
            return;
        }

        var edited = {};
        angular.forEach($scope.polGroups, function(group) {
            if (group.touched) {
                edited[group.pol] = group.emailIds;
            }
        });

        var groups = [];
        var byPol = {};

        angular.forEach($scope.cargoAriivalReportBeanDtl, function(row) {

            if (!row.check) {
                return;
            }

            var pol = (row.pol == null ? '' : String(row.pol).trim());
            var group = byPol[pol];

            if (group == undefined) {
                group = {
                    pol : pol,
                    emailIds : '',
                    mloNames : '',
                    bookingCount : 0,
                    teus : 0,
                    touched : false,
                    seenEmails : {},
                    seenMlos : {}
                };
                byPol[pol] = group;
                groups.push(group);
            }

            group.bookingCount = group.bookingCount + 1;

            var teus = parseInt(row.teus, 10);
            group.teus = group.teus + (isNaN(teus) ? 0 : teus);

            var mlo = (row.mlo == null ? '' : String(row.mlo).trim());
            if (mlo != '' && group.seenMlos[mlo] == undefined) {
                group.seenMlos[mlo] = true;
                group.mloNames = (group.mloNames == '' ? mlo : group.mloNames + ', ' + mlo);
            }

            var mails = (row.mloemail == null ? '' : String(row.mloemail));
            angular.forEach(mails.replace(/;/g, ',').split(','), function(mail) {
                var address = mail.trim();
                if (address == '') {
                    return;
                }
                if (group.seenEmails[address.toLowerCase()] == undefined) {
                    group.seenEmails[address.toLowerCase()] = true;
                    group.emailIds = (group.emailIds == '' ? address : group.emailIds + ', ' + address);
                }
            });
        });

        angular.forEach(groups, function(group) {
            if (edited[group.pol] != undefined) {
                group.emailIds = edited[group.pol];
                group.touched = true;
            }
        });

        $scope.polGroups = groups;
    }

    $scope.markPolGroupEdited = function(group) {
        group.touched = true;
    }

    // Only the fields CargoArrivalPolGroupBean knows about. The bookkeeping the
    // summary keeps for itself would be rejected on bind.
    $scope.polGroupsPayload = function() {
        var payload = [];
        angular.forEach($scope.polGroups, function(group) {
            payload.push({
                'pol' : group.pol,
                'emailIds' : group.emailIds,
                'mloNames' : group.mloNames,
                'bookingCount' : group.bookingCount,
                'teus' : group.teus
            });
        });
        return payload;
    }
    
    $scope.print = function(cargoObject,listCargodetails)
    {   
        console.log(cargoObject);
        var divContents = $("#cargoArrivalNotice").html();
        var printWindow = window.open('', '', 'height=800,width=1024');
        printWindow.document.write('<html><head><style media="print">@page {size: landscape}</style><style>.width_5 {width: 5%; }.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;}.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 2px; padding-right: 2px;font-family: Arial, Helvetica, sans-serif;font-size: 8px; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 2px;padding-right: 2px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8px;  font-style: normal;  text-decoration: none;}</style>');
        printWindow.document.write('<table height="50px" border="1" cellpadding="0" cellspacing="0" width=100% ><tbody><tr> <td colspan="30" bgcolor=#ffd06e style="text-align: center;"><span class="bold"><font size="3">CARGO ARRIVAL NOTICE</font></span></td></tr><tr><td colspan="2" class="bold">Vessel</td><td colspan="2" class="normal">'+cargoObject.vesselCode+'</td><tr><td colspan="2" class="bold">Voyage</td><td colspan="2" class="normal">'+ cargoObject.voyage+'</td></tr><tr> <td colspan="2" class="bold">PORT(POD)</td> <td colspan="2" class="normal">'+ cargoObject.port+'</td></tr></tr><tr> <td colspan="2" class="bold"> ETA</td><td colspan="2" class="normal">'+ cargoObject.eta+'</td></tr><tr> <td colspan="2" class="bold">ROTATION_NO</td><td colspan="2" class="normal">'+ cargoObject.rotationNo+'</td></tr><tr> <td colspan="2" class="bold">Next Voyage</td><td colspan="2" class="normal">'+ cargoObject.nextVoyage+'</td></tr></tbody></table>');
        printWindow.document.write('</br>');
        printWindow.document.write('<table border="0" cellpadding="0" cellspacing="0" width=100% ><tbody><tr><td>');
        printWindow.document.write(divContents);
        printWindow.document.write('</td></tr></tbody></table>');  
        printWindow.document.close();
     
        printWindow.print();
    }
    
    // Blocks the send when a POL in the summary has nobody to send to. Returns
    // false and shows which POL is short of a mail id.
    $scope.validateSendMode = function() {

        if ($scope.sendMode != 'POL') {
            return true;
        }

        $scope.buildPolGroups();

        if ($scope.polGroups.length == 0) {
            logger.logError("Tick at least one booking to mail!");
            return false;
        }

        for (var i = 0; i < $scope.polGroups.length; i++) {
            if ($scope.polGroups[i].emailIds.trim() == '') {
                logger.logError("No Email Id for POL " + $scope.polGroups[i].pol + " . Enter one below or untick its bookings!");
                return false;
            }
        }

        return true;
    }

    $scope.bulkMail=function(cargoObject,listCargodetails){

        cargoObject.eta =$('#etaDate').find(':text').val();

        if (!$scope.validateSendMode()) {
            return;
        }

        var jsonData ={
                'vessel' :cargoObject.vesselCode,
                'voyage' : cargoObject.voyage,
                'voyageWithDir' :cargoObject.voyageWithDir,
                'port' : cargoObject.port,
                'eta' : cargoObject.eta,
                'rotationNo' :cargoObject.rotationNo,
                'nextVoyage' :cargoObject.nextVoyage,
                'etaPort' : cargoObject.etaPort,
                 'lCargoArrivalReportDetailBean' :listCargodetails,
                 'sendMode' : $scope.sendMode,
                 'polGroups' : $scope.polGroupsPayload(),

        }
        $http.post('app/cargoArrival/mail', jsonData).success(function(result) {
            console.log(result);
            if (result.check) {
                logger.logSuccess("Mail Sent successfully!");
                $state.go('app.operations.vesselreport.cargoarrival');
             } else {
                 logger.logError("Mail Not Sent!");
             }
         }).error(function(data) {
             console.log("data" + data);
         });
       
    }
    
    
  $scope.UnsubscribebulkMail=function(cargoObject,listCargodetails){

        cargoObject.eta =$('#etaDate').find(':text').val();

        if (!$scope.validateSendMode()) {
            return;
        }

        var jsonData ={
                'vessel' :cargoObject.vesselCode,
                'voyage' : cargoObject.voyage,
                'voyageWithDir' :cargoObject.voyageWithDir,
                'port' : cargoObject.port,
                'eta' : cargoObject.eta,
                'rotationNo' :cargoObject.rotationNo,
                'nextVoyage' :cargoObject.nextVoyage,
                'etaPort' : cargoObject.etaPort,
                 'lCargoArrivalReportDetailBean' :listCargodetails,
                 'sendMode' : $scope.sendMode,
                 'polGroups' : $scope.polGroupsPayload(),

        }
        $http.post('app/cargoArrival/Unsubscribemail', jsonData).success(function(result) {
            console.log(result);
            if (result.check) {
                logger.logSuccess("Mail Sent successfully!");
                $state.go('app.operations.vesselreport.cargoarrival');
             } else {
                 logger.logError("Mail Not Sent!");
             }
         }).error(function(data) {
             console.log("data" + data);
         });
       
    }
    
    
    $scope.cancel = function() {
        $state.go('app.operations.vesselreport.cargoarrival');
    };
 
    $scope.loadSubList = function(index,tmpObj){
        var obj = {
                book_dtl_id : angular.copy(tmpObj.book_dtl_id),
                mlo:angular.copy(tmpObj.mlo),
                mloShortName:angular.copy(tmpObj.mloShortName),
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
                remarks: '',
                stack : angular.copy(tmpObj.stack),
                special : angular.copy(tmpObj.special),
                mloemail : '',
                copy : true,
                original : false,
        }
        tmpObj.copy=true;
        tmpObj.original=true;
        $scope.cargoAriivalReportBeanDtl.splice(index+1,0,obj);
    }

});

