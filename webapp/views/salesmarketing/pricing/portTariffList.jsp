<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb inline-block padding-left-10">
    <li>
     <a> Finance </a>
    </li>
    <li>
     <a>Control Screen</a>
    </li>
     <li>
     <a>Tariff</a>
    </li>
    <li>
     <a>Port Tariff</a>
    </li>
   </ol>
  </div>
  <div class="panel-body">
   <form class="form-horizontal" ng-submit="search(porttariff)">
    <div class="row book-widget-row">
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Period From </label>
        <div class="col-md-6 inputGroupContainer">
         <!-- <input type="date" class="form-control input-sm" name="validFrom" data-ng-model="porttariff.validFrom"> -->
          <div class="input-group input-append date" id="validFromDate">
                <input type="text" class="form-control input-sm" name="validFrom" id="validFrom" ng-model="porttariff.validFrom" />
                <span class="input-group-addon add-on"><span class="glyphicon glyphicon-calendar"></span>
            </div>
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Period To </label>
        <div class="col-md-6 inputGroupContainer">
         <div class="input-group input-append date" id="validToDate">
                <input type="text" class="form-control input-sm" name="validTo" id="validTo" ng-model="porttariff.validTo" />
                <span class="input-group-addon add-on"><span class="glyphicon glyphicon-calendar"></span></span>
            </div>
         <!-- <input type="date" class="form-control input-sm" name="validTo" data-ng-model="porttariff.validTo"> -->
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" Search " ng-model="porttariff.port"
          typeahead="c as c.portCode for c in port | filter:$viewValue | limitTo:10">
        </div>
       </div>
       <div class="form-group">
        <label class="col-md-5 control-label">Copy To</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" Search " ng-model="porttariff.copyPort"
          typeahead="c as c.portCode for c in port | filter:$viewValue | limitTo:10" typeahead-min-length='1'>
        </div>
       </div>
      </fieldset>
     </div>
     <div class="col-sm-12 col-md-4 col-lg-4">
      <fieldset>
       <div class="form-group">
        <label class="col-md-5 control-label">Port Charge Type</label>
        <div class="col-md-7">
         <input type="text" class="form-control input-sm" placeholder=" Search " ng-model="porttariff.chargeType"
          typeahead="c as c.chargesname for c in chargeType | filter:startsWith($viewValue) | limitTo:10" typeahead-min-length='1'
          typeahead-on-select='onSelectmlo($item, $model, $label)'">
        </div>
       </div>
      </fieldset>
     </div>
    </div>
    <div class="row">
      <div class="col-md-12 ">
          <label class="col-md-5 control-label"><span style="color:red">* Please click 'ADD' button to create new port tariff</span></label>

      </div>
      </div>
    <div class="row text-center">
     <div class="row">
      <div class="col-md-12 ">
<security:authorize access="hasRole('${form_code}_${search}')">
       <button class="btn btn-success" type="submit" tooltip="Search">
        <i class="fa fa-search"></i>
        Search
       </button>
       </security:authorize>
       <button type="button" class="btn btn-primary" ng-click="copy(porttariff)">
        <i class="fa fa-export"></i>
        Copy
       </button>
       <button type="reset" class="btn btn-info" tooltip="Reset">
        <i class="fa fa-undo"></i>
        Reset
       </button>
       <security:authorize access="hasRole('${form_code}_${add}')">
       <button type="button" class="btn btn-success" ng-click="addPortTariff()">
        <i class="fa fa-export"></i>
        Add
       </button>
       </security:authorize>
       <a id="tbPdfExport" stype="display:none" href="filePath/QtyVSRate.xls" download="QtyVSRate.xls"></a>
      </div>
     </div>
    </div>
   </form>
  </div>
 </div>
</div>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form">
  <div class="panel-heading panel-heading-form font-bold">
   <ol class="breadcrumb padding-left-0">
    <li>
     <a>Port Tariff</a>
    </li>
   </ol>
  </div>
  <div class="panel-body " st-table="displayedCollection" st-safe-src="rowCollection">
   <div class="widget-body no-padding ">
    <div class="table-responsive ">
     <table class="table table-striped b-t b-light table-hover dataTable no-footer">
      <thead class="dataTables-Main-Head">
       <tr>
        <th class="width_12" st-sort="port">Port</th>
        <th class="width_12" st-sort="validFrom">Valid From</th>
        <th class="width_12" st-sort="validTo">Valid To</th>
        <th class="width_12" st-sort="chargeType">Charge Type</th>
        <th class="width_12" st-sort="currency">Currency</th>
        <th class="width_12">Action</th>
       </tr>
      </thead>
      <tbody ng-repeat="objPorttariffItem in displayedCollection ">
       <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'">
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.port}}" class="tool-tip-span"> {{objPorttariffItem.port}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.validFrom}}" class="tool-tip-span"> {{objPorttariffItem.validFrom}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.validTo}}" class="tool-tip-span"> {{objPorttariffItem.validTo}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.chargeType}}" class="tool-tip-span">{{objPorttariffItem.chargeType}}</span>
        </td>
        <td class="width_12">
         <span tooltip="{{objPorttariffItem.currency}}" class="tool-tip-span">{{objPorttariffItem.currency}}</span>
        </td>
        <td class="td-actions text-center">
        <security:authorize access="hasRole('${form_code}_${view}')">
        <span>
         <i class="fa  fa-eye text-success text" data-ng-click="viewRowBtn(objPorttariffItem.id)"tooltip="View" ></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${modify}')">
        <span>
         <i class="fa  fa-pencil text-success text" data-ng-click="editRowBtn(objPorttariffItem.id)" tooltip="Edit"></i>
        </span>
        </security:authorize>
        <security:authorize access="hasRole('${form_code}_${delete}')">
        <span>
         <i class="fa fa-trash-o text-danger-dker text" data-ng-click="deleteRow(objPorttariffItem.id,$index)" tooltip="Delete"></i>
        </span>
        </security:authorize>
       </td>
       </tr>
      </tbody>
     </table>
    </div>
    <footer class="panel-footer">
     <%@include file="/views/layout/panel-footer-pagination-custom.jsp"%>
    </footer>
   </div>
  </div>
 </div>

</div>
