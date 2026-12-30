<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<div class="padding-0">
 <div class="panel panel-default padding-0">
  <div class="panel-heading font-bold">TEST Calculation</div>
  <div class="panel-body">
   <div>
    <table id="dt_basic" class="table table-striped table-bordered table-hover dataTable no-footer" width="100%" role="grid"
     aria-describedby="dt_basic_info">
     <thead>
      <tr>
       <th>Charges Type</th>
       <th>Local</th>
       <th>Calculation Details</th>
      </tr>
     </thead>
     <tbody class="dataTables-Main-Body">
      <tr data-ng-class="$index % 2 == 0? 'even' : 'odd'" ng-repeat="objTranslationItem in testcalculaton">
       <td>{{objTranslationItem.chargeType}}</td>
       <td>{{objTranslationItem.output}}</td>
       <td>{{objTranslationItem.calculation}}</td>
      </tr>
     </tbody>
    </table>
   </div>
   <div class="form-actions">
    <div class="row">
     <div class="col-md-12">
      <button class="btn btn-danger" type="reset" class="btn btn-success" ng-click="closeThisDialog('button')">
       <i class="fa fa-close"></i>
       Close
      </button>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>