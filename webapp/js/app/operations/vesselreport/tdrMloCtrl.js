 
app.controller('tdrMloCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal,$state, $timeout, $location, $filter, utilsService) {
	
    $scope.podList = [];
    $scope.polList = [];
    $scope.portIsoList = [];
    
    $scope.tdrmlo = {
         voyage : '',
        vessel : '',
        lpod : [],
        pol : '',
        pod:'' ,
        portisocode:'',
        subSlot:''
         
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
    
    $scope.$watch('tdrmlo.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            });
        }
    });
 
    
 $scope.clearData=function(obj){
        
        if(obj=='VESSEL'){
            $scope.tdrmlo.vessel='';
            $('#vessel_id .selectivityId').click();
        }
        else if(obj=='VOYAGE'){
            $scope.tdrmlo.voyage='';
            $('#voyage .selectivityId').click();
        }
        else if(obj=='POD ISO CODE'){
            $scope.tdrmlo.portisocode='';
            $('#portisocode_id .selectivityId').click();
        }    else if(obj=='POL'){
            $scope.tdrmlo.pol='';
            $('#txtPol .selectivityId').click();
        }

       
    }
    
    $scope.$watch('tdrmlo.voyage', function(newValue, oldValue) {
        debugger;
        var voyageCodes= newValue;
        if (voyageCodes != "" && voyageCodes != undefined && voyageCodes != null) {
            
            $http.post('app/cargoArrival/port',voyageCodes).success(function(datas) {
                $scope.polList = datas.portList;
                $scope.portIsoList = datas.portISOList;
            }).error(function(data) {

            });
           
            var url = 'app/commonUtility/getPortByVoyage?voyageId=' + voyageCodes;
            $http.get(url).success(function(datas) {

                if (datas.portList.length > 0) {
                    $scope.podList = datas.portList;
                } else {
                    $scope.podList = [];
                    $scope.podList = 'Select';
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

                            var polCodes = "";
                            if ($scope.tdrmlo.lpod.length > 0) {
                               
                                angular.forEach($scope.tdrmlo.lpod, function(item, key) {
                                    if (polCodes == "") {
                                        polCodes = item.text;
                                    } else {
                                        polCodes += "," + item.text;
                                    }
                                    $scope.tdrmlo.pod = polCodes;
                                });
                            }
                           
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
                        if ($scope.tdrmlo.subSlot.length > 0) {
                            console.log($scope.tdrmlo.subSlot);
                            angular.forEach($scope.tdrmlo.subSlot, function(item, key) {
                                if (subSlotCodes == "") {
                                    subSlotCodes = item.text;
                                } else {
                                    subSlotCodes += "," + item.text;
                                }
                                $scope.tdrmlo.subSlot = subSlotCodes;
                            });
                        }else{
                            $scope.tdrmlo.subSlot ="";
                        }
                        console.log($scope.tdrmlo.subSlot);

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
        $state.go('app.operations.vesselreport.tdrmlo');
    };
    
    
    $scope.SendMail = function(tdrmlo) {
        if (tdrmlo.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (tdrmlo.voyage === "") {
            logger.logError("Select Voyage!");
        }else{
        $http.post('app/tdrmlo/sendMailJea', tdrmlo).success(function(response) {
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
    
    $scope.view=function(tdrmlo){
        if (tdrmlo.vessel === "") {
            logger.logError("Select Vessel!");
        } else if (tdrmlo.voyage === "") {
            logger.logError("Select Voyage!");
        } else if (tdrmlo.pol === "" ){
            logger.logError("Select Pol!");
        }
        
        else{
        
        var vesselCopy=tdrmlo.vessel;
        var portCopy=tdrmlo.pod;
        var polCopy=tdrmlo.pol;
        var voyageCopy=tdrmlo.voyage;
        var portIsocodeCopy=tdrmlo.portisocode;
        $state.go('app.operations.vesselreport.tdrmlo.view',{vessel:vesselCopy,voyage:voyageCopy,pol:polCopy,pod:portCopy,portIsoCode:portIsocodeCopy});
        }
    }

    $scope.resetAll = function(){
        $('#vessel').find('.fa-remove').click();
        $('#voyage').find('.fa-remove').click();
        $('#port_id').find('.fa-remove').click();
         $('#txtpol').find('.fa-remove').click();
    }
    
});
app.controller('tdrMloViewCtrl', function($scope, $rootScope, $http, logger, $state , $log, ngDialog, $modal, $timeout, $location, $filter, utilsService) {
	
    $scope.tdrmloViewData={
            vessel:'',
            voyage:'',
            pod:'',
            pol:'',
            portIsoCode:''
    }

    $scope.tdrmloReportBean={
            vesselCode:'',
            voyageWithDir:'',
            pod:'',
            pol:'',
            eta:'',
            rotationNo:'',
            nextVoyage:'',
            etaPort :''
    };
    
    $scope.tdrmloViewData.vessel= $state.params.vessel;
    $scope.tdrmloViewData.voyage=$state.params.voyage;
    $scope.tdrmloViewData.pod = $state.params.pod;
    $scope.tdrmloViewData.pol = $state.params.pol;
    $scope.tdrmloViewData.portIsoCode = $state.params.portIsoCode;
   
    $http.post('app/tdrmlo/viewArrivalNotice', $scope.tdrmloViewData).success(function(data) {
	
        console.log( data.ltdrmloReportBeanDtl);
        console.log(data.mloemail);
        
        $scope.tdrmloReportBean = data.tdrmloBean;
        $scope.tdrmloReportBeanDtl =  data.ltdrmloReportBeanDtl;
        
    });
    
    $('#etaDate').datetimepicker({
        format : 'DD/MM/YYYY',       
    })
    
    $scope.checkAlert = function(rowData) {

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

        angular.forEach($scope.tdrmloReportBeanDtl, function(row) {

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

    // Only the fields TdrMloPolGroupBean knows about. The bookkeeping the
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

    // Blocks the send when a POL in the summary has nobody to send to.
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
    
    $scope.print = function(tdrmloObject,listtdrdetails){   
      
        var divContents = $("#tdrmloNotice").html();
        var printWindow = window.open('', '', 'height=800,width=1024');
        printWindow.document.write('<html><head><style media="print">@page {size: landscape}</style><style>.width_5 {width: 5%; }.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;}.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 2px; padding-right: 2px;font-family: Arial, Helvetica, sans-serif;font-size: 8px; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 2px;padding-right: 2px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8px;  font-style: normal;  text-decoration: none;}</style>');
        printWindow.document.write('<table height="50px" border="1" cellpadding="0" cellspacing="0" width=100% ><tbody><tr> <td colspan="30" bgcolor=#ffd06e style="text-align: center;"><span class="bold"><font size="3">TDR MLO NOTICE</font></span></td></tr><tr><td colspan="2" class="bold">Vessel</td><td colspan="2" class="normal">'+tdrmloObject.vesselCode+'</td><tr><td colspan="2" class="bold">Voyage</td><td colspan="2" class="normal">'+ tdrmloObject.voyage+'</td></tr><tr> <td colspan="2" class="bold">PORT(POD)</td> <td colspan="2" class="normal">'+ tdrmloObject.pod+'</td></tr></tr><tr> <td colspan="2" class="bold"> ETA</td><td colspan="2" class="normal">'+ tdrmloObject.eta+'</td></tr><tr> <td colspan="2" class="bold">ROTATION_NO</td><td colspan="2" class="normal">'+ tdrmloObject.rotationNo+'</td></tr><tr> <td colspan="2" class="bold">Next Voyage</td><td colspan="2" class="normal">'+ tdrmloObject.nextVoyage+'</td></tr></tbody></table>');
        printWindow.document.write('</br>');
        printWindow.document.write('<table border="0" cellpadding="0" cellspacing="0" width=100% ><tbody><tr><td>');
        printWindow.document.write(divContents);
        printWindow.document.write('</td></tr></tbody></table>');  
        printWindow.document.close();
     
        printWindow.print();
    }
    
    $scope.bulkMail=function(tdrmloObject,listtdrdetails){

        tdrmloObject.eta =$('#etaDate').find(':text').val();

        if (!$scope.validateSendMode()) {
            return;
        }

        var jsonData ={
                'vessel' :tdrmloObject.vesselCode,
                'voyage' : tdrmloObject.voyage,
                'voyageWithDir' :tdrmloObject.voyageWithDir,
                'pod' : tdrmloObject.pod,
                'eta' : tdrmloObject.eta,
                'rotationNo' :tdrmloObject.rotationNo,
                'nextVoyage' :tdrmloObject.nextVoyage,
                'pol' : tdrmloObject.pol,
                 'ltdrMloReportDetailBean' :listtdrdetails,
                 'sendMode' : $scope.sendMode,
                 'polGroups' : $scope.polGroupsPayload(),

        }
        
        $http.post('app/tdrmlo/mail', jsonData).success(function(result) {
            console.log(result);
            if (result.check) {
                logger.logSuccess("Mail Sent successfully!");
                $state.go('app.operations.vesselreport.tdrmlo');
             } else {
                 logger.logError("Mail Not Sent!");
             }
         }).error(function(data) {
             console.log("data" + data);
         });
       
    }
    
    $scope.cancel = function() {
        $state.go('app.operations.vesselreport.tdrmlo');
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
        $scope.tdrmloReportBeanDtl.splice(index+1,0,obj);
    }

});

