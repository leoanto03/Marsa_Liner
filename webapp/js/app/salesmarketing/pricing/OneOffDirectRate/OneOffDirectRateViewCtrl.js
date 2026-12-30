app.controller('OneOffDirectRateViewDraftCtrl', function($scope, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, toaster, validationService, sharedProperties, $filter,$timeout,$stateParams) {

    $scope.odrId = sharedProperties.getObject();

    $scope.edit = true;
    $scope.customerName = '';
    

    $scope.oneOff = {
        odrId: '',
        customerName: '',
        custCategory: '',
        poliso: '',
        podiso: '',
        pol: '',
        pod: '',
        conType: '',
        vessel: '',
        voyage: '',
        service : '',
        activity: '',
        sailingDate: '',
        vTues: '',
        type: '',
        files: [],
        fileList: [],
        filename: '',
        filePath: '',
        conSize: '',
        shipment: '',
        utilization: '',
        ladenType: '',

        status: 'S',
        statusdraft:'',

        oneOffDetail: [],
    mailcontent :'',
        content:'',
        remarks:'',
    };

    $scope.customerList = [];
    $scope.polisoList = [];
    $scope.podisoList = [];
    $scope.typeList = [{
        id: 'ONE OFF',
        text: 'ONE OFF'
    }, {
        id: 'ONGOING',
        text: 'ONGOING'
    }];
    $scope.containerTypeList = [{
        id: 'IMCO',
        text: 'IMCO'
    }, {
        id: 'REEFER',
        text: 'REEFER'
    }, {
        id: 'GP',
        text: 'GP'
    }, {
        id: 'TANK',
        text: 'TANK'
    }, 
    {
        id: 'FLEXI',
        text: 'FLEXI'
    }
    
    ];
    $scope.termsofshipmentList = [{
        id: 'DIRECT',
        text: 'DIRECT'
    }, {
        id: 'CYFO',
        text: 'CYFO'
    }, {
        id: 'TBL',
        text: 'TBL'
    }];
    $scope.custCategoryList = [{
        id: 'CAT_A',
        text: 'CAT A'
    }, {
        id: 'CAT_B_NVOCC',
        text: 'CAT B NVOCC'
    }, {
        id: 'CAT_B_MLO',
        text: 'CAT B MLO'
    }, {
        id: 'CAT_C_SPL',
        text: 'CAT C SPL'
    }, {
        id: 'CAT_C',
        text: 'CAT C'
    }];
    $scope.polList = [];
    $scope.podList = [];
    $scope.containerSizeList = [{
        id: '20',
        text: '20'
    }, {
        id: '40',
        text: '40'
    }, {
        id: 'TEU',
        text: 'TEU'
    }];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.ladenTypeList = [{
        id: 'LADEN',
        text: 'LADEN'
    }, {
        id: 'EMPTY',
        text: 'EMPTY'
    }];

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.oneOff.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.oneOff.files, {
                filename: $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            $scope.oneOff.files.push({
                filename: $scope.excelfile.name,
                filepath: '',
                odrId: ''
            });

        }

    }

    /*  $scope.downloadNewFile = function(id) {
          $("#tbnewExport" + id).bind('click', function() {
              // alert('clicked');
  
          });
          $("#tbnewExport" + id).simulateClick('click');
      }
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
      }*/
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.oneOff.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.oneOff.files = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.changeSlotRate = function(val, index) {

        $scope.totalRate($scope.oneOff.oneOffDetail);
    }
    $scope.changeEwriRate = function(val, index) {

        $scope.totalRate($scope.oneOff.oneOffDetail);
    }
    $scope.changeBafRate = function(val, index) {

        $scope.totalRate($scope.oneOff.oneOffDetail);
    }

    $scope.changecontRate = function(val, index) {

        $scope.totalRate($scope.oneOff.oneOffDetail);
    }

    $scope.totalRate = function(oneOffDetail) {

        for (var i = 0; i < $scope.oneOff.oneOffDetail.length; i++) {
            var slr = parseFloat($scope.oneOff.oneOffDetail[i].slotRate);
            var ewr = parseFloat($scope.oneOff.oneOffDetail[i].ewri);
            var bafr = parseFloat($scope.oneOff.oneOffDetail[i].baf);
            var cont= parseFloat($scope.oneOff.oneOffDetail[i].conttypevalue);

            $scope.oneOff.oneOffDetail[i].total = (slr) + (ewr) + (bafr) + (cont) ;
        }
    };
    
    $scope.status=function(){
        
        var i=0;
      
         //if($scope.oneOff.status=="S"){
             var mailcontent ="<div style='color: rgb(33, 33, 33); font-family: wf_segoe-ui_normal, &quot;Segoe UI&quot;, &quot;Segoe WP&quot;, Tahoma, Arial, sans-serif, serif, EmojiFont; font-size: 15px; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 10pt;'><font size='2'><span style='font-size: 11pt;'>&nbsp;</span></font></span></font></div>"+

             "<table border='0' cellpadding='0' cellspacing='0' style='color: rgb(33, 33, 33); font-family: wf_segoe-ui_normal, &quot;Segoe UI&quot;, &quot;Segoe WP&quot;, Tahoma, Arial, sans-serif, serif, EmojiFont; font-size: 15px; border-collapse: collapse; width: 449.6pt;' width='749'>"+
                "<tbody>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border: 1pt solid windowtext;' width='343'>"+
                        "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>CUSTOMER</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.customerName+"</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='25' style='height: 15pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 15pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>&nbsp;</td>"+
                         "<td style='width: 243.25pt; height: 15pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>POL-POD</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.pol+" - " +$scope.oneOff.pod+"</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>&nbsp;</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>ONE OFF OR ONGOING</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.type+"</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                        "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>&nbsp;</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>EXPECTED VOLUME IN TEUS&nbsp;</span></font></div>"+
                         "</td>"+
                       "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px 0px 12pt;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.vTues+"</span></font></div>"+

                         //"<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>(OVER &amp; ABOVE DF VOL. 75 TEUS)</span></font></div>"+
                         "</td>"+
                    "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                        "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>&nbsp;</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                        "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>20&rsquo; OR 40&rsquo;</span></font></div>"+
                        "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.conSize+"</span></font></div>"+
                        "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                        "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>LADEN/ MTY</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.ladenType+"</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                    "<tr height='29' style='height: 17.9pt;'>"+
                        "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>&nbsp;</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>IMCO / REEFER / GP / TANK/FLEXI</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.conType+"</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                        "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                        "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>SHIPMENT DIRECT / CYFO / TBL</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.shipment+"</span></font></div>"+
                         "</td>"+
                    "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                         "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>&nbsp;</span></font></div>"+
                         "</td>"+
                     "</tr>"+
                     "<tr height='29' style='height: 17.9pt;'>"+
                         "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>VESSEL/VOYAGE</span></font></div>"+
                         "</td>"+
                        "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                         "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.vesselName+" - " +$scope.oneOff.voyage+"</span></font></div>"+

                         "<div>&nbsp;</div>"+
                        "</td>"+
                     "</tr>"+
                     
                     "<tr height='29' style='height: 17.9pt;'>"+
                     "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                     "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>Service</span></font></div>"+
                     "</td>"+
                    "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                     "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.service+"</span></font></div>"+

                     "<div>&nbsp;</div>"+
                    "</td>"+
                 "</tr>"+
                 
                 "<tr height='29' style='height: 17.9pt;'>"+
                 "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                 "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>Activity</span></font></div>"+
                 "</td>"+
                "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                 "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.activity+"</span></font></div>"+

                 "<div>&nbsp;</div>"+
                "</td>"+
             "</tr>"+
                 
                 "<tr height='29' style='height: 17.9pt;'>"+
                 "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
                 "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>Vessel Utilization</span></font></div>"+
                 "</td>"+
                "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
                 "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.utilization+"</span></font></div>"+

                 "<div>&nbsp;</div>"+
                "</td>"+
             "</tr>"+
             
             "<tr height='29' style='height: 17.9pt;'>"+
             "<td nowrap='nowrap' style='width: 206.35pt; height: 17.9pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='343'>"+
             "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>Sailing Date</span></font></div>"+
             "</td>"+
            "<td style='width: 243.25pt; height: 17.9pt; padding: 0px 5.4pt; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='405'>"+
             "<div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.sailingDate+"</span></font></div>"+

             "<div>&nbsp;</div>"+
            "</td>"+
         "</tr>"+
                     
                     
                     
                     
                     
                 "</tbody>"+
             "</table>"+

             "<p>&nbsp;</p>"+
           "<table border='0' cellpadding='0' cellspacing='0' style='color: rgb(33, 33, 33); font-family: wf_segoe-ui_normal, &quot;Segoe UI&quot;, &quot;Segoe WP&quot;, Tahoma, Arial, sans-serif, serif, EmojiFont; font-size: 15px; border-collapse: collapse; width: 611.6pt;' width='1019'>"+
             "<tbody>"+
             "<tr height='47' style='height: 28.7pt;'>";
             
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize != "20" && $scope.oneOff.ladenType != "EMPTY" && $scope.oneOff.conSize != "40" || $scope.oneOff.conSize == "TEU"){
    mailcontent=mailcontent+"<td style='width: 238.1pt; height: 28.7pt; padding: 0px 5.4pt; border: 1pt solid windowtext;' width='396'>&nbsp;</td>"+
    "<td style='width: 94.5pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='157'>"+
    "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>Slot Rate</b></span></font></div>"+
    "</td>";

}
             if($scope.oneOff.ladenType == "LADEN" && $scope.oneOff.conSize == "20"){
               mailcontent=mailcontent+"<td style='width: 238.1pt; height: 28.7pt; padding: 0px 5.4pt; border: 1pt solid windowtext;' width='396'>&nbsp;</td>"+
             "<td style='width: 94.5pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='157'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>Slot Rate-Laden/20'</b></span></font></div>"+
             "</td>";
             }
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize == "20"){
                 mailcontent=mailcontent+"<td style='width: 238.1pt; height: 28.7pt; padding: 0px 5.4pt; border: 1pt solid windowtext;' width='396'>&nbsp;</td>"+
               "<td style='width: 94.5pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='157'>"+
               "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>Slot Rate-Empty/20'</b></span></font></div>"+
               "</td>";
               }
             if($scope.oneOff.ladenType == "LADEN" && $scope.oneOff.conSize == "40"){
                 mailcontent=mailcontent+"<td style='width: 238.1pt; height: 28.7pt; padding: 0px 5.4pt; border: 1pt solid windowtext;' width='396'>&nbsp;</td>"+
               "<td style='width: 94.5pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='157'>"+
               "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>Slot Rate-Laden/40'</b></span></font></div>"+
               "</td>";
               }
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize == "40"){
                 mailcontent=mailcontent+"<td style='width: 238.1pt; height: 28.7pt; padding: 0px 5.4pt; border: 1pt solid windowtext;' width='396'>&nbsp;</td>"+
               "<td style='width: 94.5pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='157'>"+
               "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>Slot Rate-Empty/40'</b></span></font></div>"+
               "</td>"
               }
             
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize != "20" && $scope.oneOff.ladenType != "EMPTY" && $scope.oneOff.conSize != "40" || $scope.oneOff.conSize == "TEU"){
                 mailcontent=mailcontent+" <td style='width: 82.1pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='136'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>EWRI</b></span></font></div>"+
                 "</td>";

             }
             
             if($scope.oneOff.ladenType == "LADEN" && $scope.oneOff.conSize == "20"){
             mailcontent=mailcontent+" <td style='width: 82.1pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='136'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>EWRI-Laden/20'</b></span></font></div>"+
             "</td>";
             }
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize == "20"){
                 mailcontent=mailcontent+" <td style='width: 82.1pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='136'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>EWRI-Empty/20'</b></span></font></div>"+
                 "</td>";
                 }
             if($scope.oneOff.ladenType == "LADEN" && $scope.oneOff.conSize == "40"){
                 mailcontent=mailcontent+" <td style='width: 82.1pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='136'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>EWRI-Laden/40'</b></span></font></div>"+
                 "</td>";
                 }
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize == "40"){
                 mailcontent=mailcontent+" <td style='width: 82.1pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='136'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>EWRI-Empty/40'</b></span></font></div>"+
                 "</td>";
                 }
             
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize != "20" && $scope.oneOff.ladenType != "EMPTY" && $scope.oneOff.conSize != "40" || $scope.oneOff.conSize == "TEU"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>BAF</b></span></font></div>"+
                 "</td>";

             }
             
             if($scope.oneOff.ladenType == "LADEN" && $scope.oneOff.conSize == "20"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>BAF-Laden/20'</b></span></font></div>"+
             "</td>";
             }
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize == "20"){
                 mailcontent=mailcontent+ "<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>BAF-Empty/20'</b></span></font></div>"+
                 "</td>";
                 }
             if($scope.oneOff.ladenType == "LADEN" && $scope.oneOff.conSize == "40"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>BAF-Laden/40'</b></span></font></div>"+
                 "</td>";
                 }
             if($scope.oneOff.ladenType != "LADEN" && $scope.oneOff.conSize == "40"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>BAF-Empty/40'</b></span></font></div>"+
                 "</td>";
                 }
             mailcontent=mailcontent+"<td style='width: 108pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='180'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>TOTAL</b></span></font></div>"+
             "</td>";
             
             if($scope.oneOff.conType=="IMCO"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>IMCO</b></span></font></div>"+
                 "</td>";
                 }
             
             if($scope.oneOff.conType=="REEFER"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>REEFER</b></span></font></div>"+
                 "</td>";
                 }
             
             if($scope.oneOff.conType=="GP"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>GP</b></span></font></div>"+
                 "</td>";
                 }
             
             if($scope.oneOff.conType=="TANK"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>TANK</b></span></font></div>"+
                 "</td>";
                 }
             
             if($scope.oneOff.conType=="FLEXI"){
                 mailcontent=mailcontent+"<td style='width: 88.9pt; height: 28.7pt; padding: 0px; border-width: 1pt; border-style: solid solid solid none; border-color: windowtext;' width='148'>"+
                 "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'><b>FLEXI</b></span></font></div>"+
                 "</td>";
                 }
             
             
             
             "</tr>";
            
             var content="";
            
             for(i=0;i<$scope.oneOff.oneOffDetail.length;i++){
                content=content+"<tr height='41' style='height: 25.15pt;'>"+
             " <td style='width: 238.1pt; height: 25.15pt; padding: 0px 5.4pt; border-width: 1pt; border-style: none solid solid; border-color: windowtext;' width='396'>"+
             " <div style='margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.oneOffDetail[i].rateType+"</span></font></div>"+
             "</td>"+
             "<td style='width: 94.5pt; height: 25.15pt; padding: 0px; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='157'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.oneOffDetail[i].slotRate+"</span></font></div>"+
            "</td>"+
            "<td style='width: 82.1pt; height: 25.15pt; padding: 0px; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='136'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.oneOffDetail[i].ewri+"</span></font></div>"+
             "</td>"+
             "<td style='width: 88.9pt; height: 25.15pt; padding: 0px; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='148'>"+
             " <div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.oneOffDetail[i].baf+"</span></font></div>"+
             "</td>"+
            "<td style='width: 108pt; height: 25.15pt; padding: 0px; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='180'>"+
            "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.oneOffDetail[i].total+"</span></font></div>"+
             "</td>"+
             "<td style='width: 108pt; height: 25.15pt; padding: 0px; border-style: none solid solid none; border-right-width: 1pt; border-bottom-width: 1pt; border-right-color: windowtext; border-bottom-color: windowtext;' width='180'>"+
             "<div align='center' style='text-align: center; margin: 0px;'><font size='2' style='font-family: Calibri, sans-serif, serif, EmojiFont;'><span style='font-size: 11pt;'>"+$scope.oneOff.oneOffDetail[i].conttypevalue+"</span></font></div>"+
              "</td>"+
            "</tr>";
           }
             content=content+
             "</tbody>"+
             "</table>"
        if ($scope.oneOff.status == "S") {
            var keys = Object.keys(CKEDITOR.instances);
            $scope.oneOff.mailcontent = mailcontent.concat(" ", content);
            CKEDITOR.instances[keys[0]].setData($scope.oneOff.mailcontent);
            CKEDITOR.config.height = "500px"
           } 
             
             
        };
       
       var oneOffObj = angular.copy($scope.oneOff,oneOffObj);
       var arrayOfValues = Object.keys(oneOffObj);
       $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
           var _lastUpdatedValue = null;
           angular.forEach(watchGroupList, function(value) {
               if (newValuesObj[value] != oldValuesObj[value])
                   _lastUpdatedValue = value;
           });
           $scope.selectedObj = newValuesObj;
           return _lastUpdatedValue;
       };
       
       //To watch a Object Collection
       $scope.$watchCollection('oneOff', function(newVal, oldVal) {
           if(newVal !=undefined){
               $timeout(function() {
               $scope.status();
               }, 1000, false);
               //$scope.$watch()
           }
       },true);


    $scope.getDropdownvalue = function() {

        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
            var index = $scope.mloList.findIndex(x=>x.id === $scope.oneOff.customerName);
            $scope.customerName  =$scope.mloList[index].text;
            $scope.status();
            
                       
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getVessel').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getPortISoCodeList').success(function(data) {
            $scope.polisoList = data;
            $scope.podisoList = data;
        }).error(function(datas) {
        });

        /*
         * $http.get('app/commonUtility/getPortISoCodeList').success(function(data) {
         * $scope.podisoList = data; }).error(function(datas) { });
         */

    };

    /*
     * $scope.$watch('oneOff.vessel', function(newValue, oldValue) {
     * $scope.oneOff.voyage = '' $scope.voyageList = []; if (newValue != '') {
     * $scope.onChangeVessel($scope.oneOff.vessel); } });
     */

    $scope.$watch('oneOff.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.voyageList = datas;
                $scope.vesselName=$scope.voyageList[0].vesselname;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.oneOff.voyage = '';
        }

    });
    
      $scope.$watch('oneOff.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
        var url = 'app/finalloadingsummary/fetchingActivityService?voyageCode='+ newValue
                $http.post(url).success(function(result) {
                if (result) {
                $scope.oneOff.service =result.objflsBean.service;
                $scope.oneOff.activity =result.objflsBean.activity;
            }
            }).error(function(data) {

            });
            }

    });

    $scope.$watch('oneOff.poliso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/oneOffDirect/getPortByISO?portIso=' + newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.polList = datas.portList;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.polList = [];
            // $scope.oneOff.pol = '';
        }
    });

    $scope.$watch('oneOff.podiso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/oneOffDirect/getPortByISO?portIso=' + newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.podList = datas.portList;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.podList = [];
            // $scope.oneOff.pod = '';
        }
    });

    $scope.$watch('oneOff.customerName', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {

            $http.post('app/oneOffDirect/getCustCatgo', newValue).success(function(datas) {

                $scope.customerData = datas;
                $scope.oneOff.custCategory = $scope.customerData[0].custCategory;
               /* $scope.oneOff.mailcontent="<p><strong></strong><strong>"+$scope.customerData[0].customerName+"</strong></p>"+
                "<p><strong>"+$scope.customerData[0].custCategory+"</strong></p>"*/


            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });

        }

    });

    $scope.$watchCollection('[oneOff.pol,oneOff.voyage]', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {
            $http.get('app/oneOffDirect/getSailingDate?pol=' + $scope.oneOff.pol + '&voyage=' + $scope.oneOff.voyage).success(function(datas) {
                $scope.oneOff.sailingDate = datas.sailingDate;
            }).error(function(data) {
            });
        }

    });

    $scope.getDropdownvalue();

    /**
     * load Detail Table
     */

    $scope.loadCrTable = function() {
        var crtablerow1 = {};

        crtablerow1 = {
            rateType: 'JV Pool in Rate',
            slotRate: 0,
            ewri: 0,
            baf: 0,
            total: 0
        };
        $scope.oneOff.oneOffDetail.push(crtablerow1);

        crtablerow1 = {
            rateType: 'Current Rate On File',
            slotRate: 0,
            ewri: 0,
            baf: 0,
            total: 0
        };
        $scope.oneOff.oneOffDetail.push(crtablerow1);

        crtablerow1 = {
            rateType: 'Last One Off Rate',
            slotRate: 0,
            ewri: 0,
            baf: 0,
            total: 0
        };
        $scope.oneOff.oneOffDetail.push(crtablerow1);

        crtablerow1 = {
            rateType: 'Requested Rate(One Off)',
            slotRate: 0,
            ewri: 0,
            baf: 0,
            total: 0
        };
        $scope.oneOff.oneOffDetail.push(crtablerow1);

        crtablerow1 = {
            rateType: 'Rate to be Offered',
            slotRate: 0,
            ewri: 0,
            baf: 0,
            total: 0
        };
        $scope.oneOff.oneOffDetail.push(crtablerow1);
    }

    $scope.loadCrTable();


    var idx = $scope.oneOff.oneOffDetail.findIndex(function(obj) { return obj.rateType == 'Rate to be Offered' });
    var x = idx;
    var i = 1;
    


    $scope.loadSubList = function(index, oneOffDetail) {

        if (i < 8) {
            var idxOf = oneOffDetail.findIndex(function(obj) { return obj.rateType == 'Rate to be Offered' });
            if (idxOf == idx) {

                if (oneOffDetail[idx].rateType != 'Rate to be Offered') {
                    i = oneOffDetail[x].rateType.charAt(8);
                    i++;
                    index = x + 1;
                    var obj = {

                        rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
                        slotRate: 0,
                        ewri: 0,
                        baf: 0,
                        conttypevalue:0,
                        total: 0,
                        copy: true,
                        original: false,
                    }

                    $scope.oneOff.oneOffDetail.copy = true;
                    $scope.oneOff.oneOffDetail.original = true;
                    $scope.oneOff.oneOffDetail.splice(index, 0, obj);
                    x++;

                } else {
                    var obj = {

                        rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
                        slotRate: 0,
                        ewri: 0,
                        baf: 0,
                        conttypevalue:0,
                        total: 0,
                        copy: true,
                        original: false,
                    }
                    index++;

                    $scope.oneOff.oneOffDetail.copy = true;
                    $scope.oneOff.oneOffDetail.original = true;
                    $scope.oneOff.oneOffDetail.splice(index, 0, obj);
                }
            } else {
                x = idxOf - 1;
                i = oneOffDetail[x].rateType.charAt(8);
                i++;
                index = x + 1;
                var obj = {

                    rateType: 'Request ' + [i] + '- Requested Rate(One Off) ',
                    slotRate: 0,
                    ewri: 0,
                    baf: 0,
                    conttypevalue:0,
                    total: 0,
                    copy: true,
                    original: false,
                }

                $scope.oneOff.oneOffDetail.copy = true;
                $scope.oneOff.oneOffDetail.original = true;
                $scope.oneOff.oneOffDetail.splice(index, 0, obj);
                x++;

            }


        } else {
            logger.logError("Requested Additional Rows are allowed only upto 8 Rows");
        }
    }



    var j = 1;

    $scope.loadSubList1 = function(index, oneOffDetail) {

        var idxn = oneOffDetail.length;
        var y = idxn - 1;

        if (j < 8) {
            if (oneOffDetail[y].rateType != 'Rate to be Offered') {
                j = oneOffDetail[y].rateType.charAt(8);
                j++;
                index = y + 1;
                var obj = {

                    rateType: 'Request ' + [j] + '- Rate to be Offered ',
                    slotRate: 0,
                    ewri: 0,
                    baf: 0,
                    conttypevalue:0,
                    total: 0,
                    copy: true,
                    original: false,
                }

                $scope.oneOff.oneOffDetail.copy = true;
                $scope.oneOff.oneOffDetail.original = true;
                $scope.oneOff.oneOffDetail.splice(index, 0, obj);

            } else {
                var obj = {

                    rateType: 'Request ' + [j] + '- Rate to be Offered ',
                    slotRate: 0,
                    ewri: 0,
                    baf: 0,
                    conttypevalue:0,
                    total: 0,
                    copy: true,
                    original: false,
                }
                index++;

                $scope.oneOff.oneOffDetail.copy = true;
                $scope.oneOff.oneOffDetail.original = true;
                $scope.oneOff.oneOffDetail.splice(index, 0, obj);
            }
            y++;

        } else {
            logger.logError("Requested Additional Rows are allowed only upto 8 Rows");
        }

    }



    $scope.cancel = function() {
        $location.path("/oneoffdirectrate/list");
        //$state.reload();
    };
    
    var odrId1=$stateParams.odrId;
    $scope.odrId=odrId1
    if ($scope.odrId == undefined) {
        var customerName = $scope.oneOff.customerName;
        var custCategory = $scope.oneOff.custCategory;
        var poliso = $scope.oneOff.poliso;
        var podiso = $scope.oneOff.podiso;
        var pol = $scope.oneOff.pol;
        var pod = $scope.oneOff.pod;
        var conType = $scope.oneOff.conType;
        var vessel = $scope.oneOff.vessel;
        var voyage = $scope.oneOff.voyage;
        var sailingDate = $scope.oneOff.sailingDate;
        var vTues = $scope.oneOff.vTues;
        var type = $scope.oneOff.type;
        var type2 = $scope.oneOff.type2;
        var shipment = $scope.oneOff.shipment;
        var utilization = $scope.oneOff.utilization;
        var ladenType = $scope.oneOff.ladenType;
        var files = $scope.oneOff.files;
        $scope.edit = false;

    } else {
        
        
        $http.post('app/oneOffDirect/viewdraft', $scope.odrId).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
            } else {
                $scope.edit = true;
                $scope.oneOff = angular.copy(result);
                $scope.oneOff.customerName = angular.copy(result.customerName);
                $scope.oneOff.oneOffDetail = angular.copy(result.lOneOffBean);
                $scope.oneOff.fileList = angular.copy(result.files);
                $scope.oneOff.files = angular.copy(result.files);
                $scope.oneOff.status="S"
                    
                    $timeout(function() {
                        var keys = Object.keys(CKEDITOR.instances);
                        $scope.oneOff.mailcontent=CKEDITOR.instances[keys[0]].setData(result.mailcontent);
                     }, 1000, false);
                
                $timeout(function(){ 
                    $scope.oneOff.sailingDate = angular.copy(result.sailingDate.toString());
                },300);
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    
    $scope.updateapprovedraft = function(oneOffDirectForm, oneOff) {
        var keys = Object.keys(CKEDITOR.instances);
        $scope.oneOff.mailcontent = CKEDITOR.instances[keys[0]].getData();
        if (new validationService().checkFormValidity($scope.oneOffDirectForm)) {
            $scope.oneOff.odrId = $scope.odrId;
            var updateData = $scope.oneOff;

            var myURL = 'app/oneOffDirect/updateapprovedraft';
            $http({
                url: myURL,
                data: updateData,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            }).success(function(data) {

                if (data.success == true) {
                    if ($scope.files.length > 0) {
                        for (var i = 0; i < $scope.files.length; i++) {
                            angular.forEach($scope.files[i], function(files, index) {
                                var frmData = new FormData();
                                // files.append("filename", data.)
                                frmData.append("file", files);
                                frmData.append("odrId", data.odrId);
                                $.ajax({
                                    type: "POST",
                                    url: "app/oneOffDirect/saveuploadfile",
                                    data: frmData,
                                    contentType: false,
                                    processData: false,
                                    success: function(result) {
                                    }
                                });
                            });
                        }

                    }

                    logger.logSuccess(" Updated approved draft Successfully");
                    $location.path("/oneoffdirectrate/list");

                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                logger.logError("Error!");
            });
        }

        else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.oneOffDirectForm.$validationSummary), 555000, 'trustedHtml');
        }

    };
    
    
    $scope.rejectdraft = function(oneOffDirectForm, oneOff) {
        var keys = Object.keys(CKEDITOR.instances);
        $scope.oneOff.mailcontent = CKEDITOR.instances[keys[0]].getData();
        if (new validationService().checkFormValidity($scope.oneOffDirectForm)) {
            $scope.oneOff.odrId = $scope.odrId;
            var updateData = $scope.oneOff;

            var myURL = 'app/oneOffDirect/rejectdraft';
            $http({
                url: myURL,
                data: updateData,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            }).success(function(data) {

                if (data.success == true) {
                    if ($scope.files.length > 0) {
                        for (var i = 0; i < $scope.files.length; i++) {
                            angular.forEach($scope.files[i], function(files, index) {
                                var frmData = new FormData();
                                // files.append("filename", data.)
                                frmData.append("file", files);
                                frmData.append("odrId", data.odrId);
                                $.ajax({
                                    type: "POST",
                                    url: "app/oneOffDirect/saveuploadfile",
                                    data: frmData,
                                    contentType: false,
                                    processData: false,
                                    success: function(result) {
                                    }
                                });
                            });
                        }

                    }

                    logger.logSuccess(" Reject draft Successfully");
                    $location.path("/oneoffdirectrate/list");

                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                logger.logError("Error!");
            });
        }

        else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.oneOffDirectForm.$validationSummary), 555000, 'trustedHtml');
        }

    };

    var dropzone = false; //is dropzone used? True or false. Default - false. True if used.
    var total_bytes_uploaded = 0;
    var limit_size = 512000;  // 500 KB * 1024 byte/KB = 512000 bytes.



    // DROP ZONE
    function handleFileSelect2(evt) {
        //total_bytes_uploaded = 0;
        evt.stopPropagation();
        evt.preventDefault();
        dropzone = true;
        handleFileSelect3(evt, dropzone);
        dropzone = false;
    }

    function handleDragOver(evt) {
        evt.stopPropagation();
        evt.preventDefault();
        evt.dataTransfer.dropEffect = 'copy'; // Explicitly show this is a copy.
    }

    // Setup the Drag n' Drop listeners.
    //    var dropZone = document.getElementById('drop_zone');
    //    dropZone.addEventListener('dragover', handleDragOver, false);
    //    dropZone.addEventListener('drop', handleFileSelect2, false);

    var dropZone = document.getElementById('drop_zone');
    if (dropZone) {
        dropZone.addEventListener('dragover', handleDragOver, false);
        dropZone.addEventListener('drop', handleFileSelect2, false);
    }





    // PROGRESS BAR
    var reader;
    var progress = document.querySelector('.percent');

    function updateProgress(evt) {
        // evt is a ProgressEvent.
        if (evt.lengthComputable) {
            var percentLoaded = Math.round((evt.loaded / evt.total) * 100);
            // Increase the progress bar length.
            if (percentLoaded < 100) {
                progress.style.width = percentLoaded + '%';
                progress.textContent = percentLoaded + '%';
            }
        }
    }

    function abortRead() {
        reader.abort();
    }

    function errorHandler(evt) {
        switch (evt.target.error.code) {
            case evt.target.error.NOT_FOUND_ERR:
                alert('File Not Found!');
                break;
            case evt.target.error.NOT_READABLE_ERR:
                alert('File is not readable');
                break;
            case evt.target.error.ABORT_ERR:
                break; // noop
            default:
                alert('An error occurred reading this file.');
        }
    }
    var today = new Date();
    function handleFileSelect3(evt, dropzone) {
//      debugger;
        total_bytes_uploaded = 0;   //reset total bytes counting
        if (dropzone == true) {
            var dropbox_files = evt.dataTransfer.files; //evt.dataTransfer.files not available inside reader.onload, so store this here.
        }
        // Reset progress indicator on new file selection.
        progress.style.width = '0%';
        progress.textContent = '0%';
        reader = new FileReader();
        reader.onerror = errorHandler;
        reader.onprogress = updateProgress;
        reader.onabort = function(e) {
            alert('File read cancelled');
        };
        reader.onloadstart = function(e) {
            document.getElementById('progress_bar').className = 'loading';
        };
        reader.onload = function(e) {
            // Ensure that the progress bar displays 100% at the end.
            progress.style.width = '100%';
            progress.textContent = '100%';
            setTimeout("document.getElementById('progress_bar').className='';", 2000);

            //fill result file-list for 3-rd example
            //___BEGIN___
            var files = (dropzone == true) ? dropbox_files : evt.target.files; // FileList object

            // files is a FileList of File objects. List some properties.
            var output = [];
            for (var i = 0, f; f = files[i]; i++) {
                total_bytes_uploaded = total_bytes_uploaded + f.size;
                output.push('<li><strong>', escape(f.name), '</strong> (', f.type || 'n/a', ') - ',
                    f.size, ' bytes, last modified: ',
                    f.lastModifiedDate ? f.lastModifiedDate.toLocaleDateString() : 'n/a',
                    '</li>');
            }
//          debugger;
            if (files.length > 0) {
                $scope.files.push(files);
            }

            //filelist generated...

            if (total_bytes_uploaded > limit_size) {
                //add oversize notification...
                output.push('<li><strong><font color="red">total_size (', total_bytes_uploaded, ' bytes) > limit_size (', limit_size, ' bytes)</font></string></li>');
            }
            document.getElementById('file_list3').innerHTML = '<ul>' + output.join('') + '</ul>';
            //___END___
        };

    }

    //    document.getElementById('files1').addEventListener('change', handleFileSelect3, false);
    var dropZone1 = document.getElementById('files1');
    if (dropZone1) {
        addEventListener('change', handleFileSelect3, false);
        
        
    }
  
});
app.controller('oneOffDtlCtrl', function($scope,$http, $filter,logger){
    
    $scope.$watch('oneOff.oneOffDetail[trIndex].slotRate', function(newVal, oldVal) {
           if(newVal !=undefined){
               $scope.status();
               //$scope.$watch()
           }
       },true);
       
     $scope.$watch('oneOff.oneOffDetail[trIndex].ewri', function(newVal, oldVal) {
           if(newVal !=undefined){
               $scope.status();
               //$scope.$watch()
           }
       },true);
       
     $scope.$watch('oneOff.oneOffDetail[trIndex].baf', function(newVal, oldVal) {
           if(newVal !=undefined){
               $scope.status();
               //$scope.$watch()
           }
       },true);
     
     $scope.$watch('oneOff.oneOffDetail[trIndex].conttypevalue', function(newVal, oldVal) {
         if(newVal !=undefined){
             $scope.status();
             //$scope.$watch()
         }
     },true);
})
