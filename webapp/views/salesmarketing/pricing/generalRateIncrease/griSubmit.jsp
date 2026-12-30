<%@ taglib prefix="security" uri="http://www.springframework.org/security/tags"%>
<div class="wrapper-md">
 <div class="panel panel-default panel-default-form ">
  <%@include file="/views/layout/panel-header-form.jsp"%>
  <div class="panel-body">
   <table class="table table-striped b-t b-light">
    <tr>
     <td>Surcharge Charges:</td>
     <td c>{{object.serviceCode}}</td>
     <td>POL:</td>
     <td>{{object.pol}}</td>
     <td>POD:</td>
     <td>{{object.pod}}</td>
     <td>Valid From:</td>
     <td>{{object.validFrom}}</td>
     <td>Valid To:</td>
     <td>{{object.validTo}}</td>
    </tr>
    <tr>
     <th colspan=2>M20</th>
     <th colspan=2>M40</th>
     <th colspan=1>M45</th>
     <th colspan=2>D20</th>
     <th colspan=2>D40</th>
     <th colspan=1>D45</th>
     
    </tr>
    <tr>
     <td colspan=2>
      <div class="row">
       <div class="col-xs-12">
        <input type="text" class="form-control input-sm text-right" ng-model="data.M20" ><!-- ng-keyup="chargescalc(data.M20,data,'M20','M40','M45')" -->
       </div>
      </div>
     </td>
     <td colspan=2>
      <div class="row">
       <div class="col-xs-12">
        <input type="text" class="form-control input-sm text-right" ng-model="data.M40">
       </div>
      </div>
     </td>
     <td colspan=1>
      <div class="row">
       <div class="col-xs-12">
        <input type="text" class="form-control input-sm text-right" ng-model="data.M45">
       </div>
      </div>
     </td>
     <td colspan=2>
      <div class="row">
       <div class="col-xs-12">
        <input type="text" class="form-control input-sm text-right" ng-model="data.D20" ><!-- //ng-keyup="chargescalc(data.D20,data,'D20','D40','D45')" -->
       </div>
      </div>
     </td>
     <td colspan=2>
      <div class="row">
       <div class="col-xs-12">
        <input type="text" class="form-control input-sm text-right" ng-model="data.D40">
       </div>
      </div>
     </td>
     <td colspan=1>
      <div class="row">
       <div class="col-xs-12">
        <input type="text" class="form-control input-sm text-right" ng-model="data.D45">
       </div>
      </div>
     </td>
    </tr>
   </table>
   <table class="table table-striped b-t b-light" ng-show="gridata.length != 0">
    <tr>
     <th>QUOTATION NO</th>
     <th>MLO</th>
     <th>PAYER</th>
     <th>SERVICE</th>
     <th>SURCHARGE</th>
     <th>POL</th>
     <th>POD</th>
     <th>VALID FROM</th>
     <th>VALID TILL</th>
     <th>
      <label class="i-checks m-b-none">
       <input type="checkbox" ng-model="selectAll" id="selectall" ng-click="checkAll()">
       <i></i>
      </label>
     </th>
    </tr>
    <tr ng-repeat="(trIndex, obj)  in gridata">
    <td>{{obj.quotationNo}}</td>
    <td>{{obj.mlo}}</td>
    <td>{{obj.payer}}</td>
    <td>{{obj.serviceName}}</td>
     <td>{{obj.surcharge}}</td> 
    <td>{{obj.pol}}</td>
    <td>{{obj.pod}}</td>
    <td>{{obj.validfromDate}}</td>
    <td>{{obj.validtillDate}}</td>
       <td>
         <label class="i-checks m-b-none">
          <input type="checkbox" ng-model="obj.select" class="case" name="case" id="select{{trIndex}}" value="{{trIndex}}"   ng-click="changeCheckAll()">
          <i></i>
         </label>
        </td>
    
    </tr>
   </table>
   <table class="table table-striped b-t b-light" ng-show="gridata.length == 0">
    <tr>
     <td class="text-center">There is no quotation for this Combinations</td>
    </tr>
    <tr>
    </tr>
   </table>
  </div>
     <div class="row">
     <div class="col-sm-12 col-md-12 col-lg-12">
      <div class="content">
       <div class="form-actions">
        <div class="row">
         <div class="col-md-12">
       <button class="btn btn-success" ng-click="modify()" type="button">Modify</button>
   <button class="btn btn-danger" ng-click="cancel()" type="button">Close</button>
         </div>
        </div>
       </div>
      </div>
     </div>
    </div>
 
 </div>
</div>
