<div class="wrapper-md">
  <div class="panel panel-default panel-default-form"> 
  <%@include file="/views/layout/panel-header-form.jsp"%>		
  <!-- <div class="panel-heading panel-heading-form font-bold"> 
   <ol class="breadcrumb inline-block padding-left-10">
   <li>
     <a>EDI</a>
    </li>
    <li>
     <a x-ui-sref="">Add</a>
    </li>
   </ol> -->
  </div>
  <div class="panel-body">
   <div class="row book-widget-row">
     <div class="col-sm-12 col-md-3 col-lg-3">
     <fieldset>
      <div class="form-group ">
       <label class="col-md-5 control-label">EDI Type</label>
       <div class="col-md-7">
       <select data-ng-model="templatename" style="width: 200px" class="form-control ">
         <option value="" selected>-- Select --</option>
         <option value="IFTMIN">IFTMIN</option>
        
        </select>
       </div>
      </div>
     </fieldset>
    </div>
    <div class="col-sm-12 col-md-3 col-lg-3">
     <fieldset>
      <div class="form-group">
        <label class="col-md-4 control-label">Customer</label>
        <div class="col-md-7">
         <div id="mloMaster" class="selectivity-input example-input selectivity-slot   pol_sel ">
          <div class="selectivity-single-select">
           <input type="text" class="selectivity-single-select-input  " ng-model="pol">
           <div class="selectivity-single-result-container">
            <div class="selectivity-placeholder"></div>
           </div>
           <i class="fa fa-sort-desc selectivity-caret"></i>
          </div>
         </div>
        </div>
       </div>
   
     </fieldset>
    </div>
    <div class="col-sm-12 col-md-3 col-lg-3">
     <fieldset>
      <div class="form-group">
       <label class="col-md-5 control-label">Section</label>
       <div class="col-md-7 ">
        <select data-ng-model="typesOfRow" style="width: 200px" class="form-control ">
         <option value="" selected>-- Select --</option>
         <option value="Header">Header</option>
         <option value="Detail Row">Detail Row</option>
         <option value="Single Row">Single Row</option>
         <option value="Footer">Footer</option>
         <option value="FileFormat">File Format</option>
        </select>
       </div>
      </div>
     </fieldset>
    </div>
    <div class="col-sm-12 col-md-3 col-lg-3">
     <fieldset>
      <div class="form-group">
       <label class="col-md-5 control-label"></label>
       <div class="col-md-7 ">
        <button ng-click="addTable(typesOfRow)" class="btn btn-success">Add</button>
       </div>
      </div>
     </fieldset>
    </div>
   </div>
   <div class="" ng-repeat="table in tables">
    <form name="userForm{{$index}}" novalidate>
     <h4>
      <b>{{table.sectionname}}</b>
     </h4>
     <div class="row book-widget-row">
      <div class="col-sm-12 col-md-3 col-lg-3">
       <fieldset>
        <div class="form-group">
         <label class="col-md-5 control-label">Section</label>
         <div class="col-md-7 ">
          <select data-ng-model="middleOfRow" style="width: 200px" class="form-control ">
           <option value="" selected>-- Select --</option>
           <option value="Header">Header</option>
           <option value="Detail Row">Detail Row</option>
           <option value="Single Row">Single Row</option>
           <option value="Footer">Footer</option>
           <option value="FileFormat">File Format</option>
          </select>
         </div>
        </div>
       </fieldset>
      </div>
      <div class="col-sm-12 col-md-3 col-lg-3"></div>
      <div class="col-sm-12 col-md-3 col-lg-3">
       <fieldset>
        <button ng-click="addMidTable(middleOfRow,table)" class="btn btn-success">Insert</button>
        <button ng-click="removeSection(table)" class="btn btn-danger">Remove</button>
       </fieldset>
      </div>
     </div>
     <br>
     <table class="table table-striped b-t b-light">
      <tr>
       <th colspan=1 class="width_1 text-center"></th>
       <th colspan=1 class="width_13 text-center">Description</th>
       <th colspan=1 class="width_10 text-center">Source</th>
       <th colspan=1 class=" width_10 text-center">Fields/Text</th>
       <th colspan=1 class="width_1 text-center">Mandatory</th>
       <th colspan=1 class="width_1 text-center">Input</th>
       <th colspan=1 class="width_1 text-center">Date</th>
       <th colspan=1 class="width_10 text-center">Length</th>
       <th colspan=1 class="width_1 text-center">Alignment Left?</th>
       <th colspan=1 class="width_10 text-center">Date Format</th>
       <th colspan=1 class="width_10 text-center">Prefix</th>
       <th colspan=1 class="width_10 text-center">Suffix</th>
       <th colspan=1 class="width_10 text-center">Padding/ Space filler</th>
       <th colspan=1 class="width_10 text-center">Delimiter (+,|,& etc.)</th>
       <th colspan=1 class="width_10 text-center">End Delimiter</th>
       <th colspan=1 class="width_10 text-center">Remove Row</th>
      </tr>
      <tbody ui-sortable ng-model="table.rows">
       <tr ng-repeat="row in table.rows">
        <td>
         <i class="glyphicon glyphicon-move"> </i>
        </td>
        <td>
         <input type="text" style="width: 100%; background-color: #d2d2ff !important;" class="form-control " ng-model="row.description" required>
        </td>
        <td>
         <select ng-change="change(row.source,row.name,table.name)" class="form-control " style="background-color: #d2d2ff !important;" ng-model="row.source" required>
          <option value="">--Select--</option>
          <option value="Database View">Database View</option>
          <option value="Static Content">Static Content</option>
          <option value="Function">Function</option>
         </select>
        </td>
        <td>
         <select id="{{table.name}}Fields{{row.name}}" class="form-control " style="width: 100%; background-color: #d2d2ff !important;" ng-model="row.fields"
          name="columnName" data-ng-options="r.columnName as r.columnName for r in columnList">
          <option value="">--Select--</option>
         </select>
         <select id="{{table.name}}func{{row.name}}" class="form-control " data-ng-model="row.functions"
          style="display: none; width: 100%; background-color: #d2d2ff !important;">
          <option value="">-- Select --</option>
          <option value="CurrentDate">Current Date()</option>
          <option value="TotalInput">No of Input(Ex:Invoice)</option>      
          <option value="Sequence">Sequence Number</option>
          <option value="Segements">Segements</option>
          <option value="noofheader">No of Header</option>
          <option value="nooffooter">No of Footer</option>
          <option value="totalnumberline">total number of records</option>
         </select>
         <input type="text" style="display: none; width: 100%; background-color: #d2d2ff !important;" class="form-control " id="{{table.name}}Text{{row.name}}" ng-model="row.textval">
        </td>
        <td>
         <label class="i-checks m-b-none">
          <input type="checkbox" ng-model="row.mandatory">
          <i></i>
         </label>
        </td>
        <td>
         <label class="i-checks m-b-none">
          <input type="checkbox" ng-model="row.input">
          <i></i>
         </label>
        </td>
        <td>
         <label class="i-checks m-b-none">
          <input type="checkbox" ng-model="row.isDate">
          <i></i>
         </label>
        </td>
        <td>
         <input type="number" class="form-control " ng-model="row.length" required style="width: 100%; background-color: #d2d2ff !important;">
        </td>
        <td>
         <label class="i-checks m-b-none">
          <input type="checkbox" ng-model="row.alignment_left">
          <i></i>
         </label>
        </td>
        <td>
         <input type="text" class="form-control " ng-model="row.dateformat">
        </td>
        <td>
         <input type="text" class="form-control " ng-model="row.prefix">
        </td>
        <td>
         <input type="text" class="form-control " ng-model="row.suffix">
        </td>
        <td>
         <input type="text" class="form-control " ng-model="row.padding_space">
        </td>
        <td>
         <input type="text" class="form-control " ng-model="row.delimiter" required style="width: 100%; background-color: #d2d2ff !important;">
        </td>
        <td>
         <input type="text" class="form-control " ng-model="row.end_delimiter">
        </td>
        <td>
         <span ng-click="removeRow(table,row)">
          <i class="glyphicon glyphicon-remove-circle"> </i>
         </span>
        </td>
       </tr>
      </tbody>
     </table>
     <button ng-click="addRow(table)" class="btn btn-primary" ng-disabled="userForm{{$index}}.$invalid">Add an item</button>
    </form>
   </div>
   <div class="row">
    <div class="col-sm-12 col-md-12 col-lg-12">
     <div class="content">
      <div class="form-actions">
       <div class="row">
        <div class="col-md-12">
         <button class="btn btn-success" type="button" ng-if="!edit" ng-click="save()">
          <i class="fa fa-save"></i>
          Save
         </button>
         <button class="btn btn-success" type="button" ng-if="edit" ng-click="save()">
          <i class="fa fa-save"></i>
          Update
         </button>
         <button class="btn btn-danger" ng-click="cancel()" type="button">
          <i class="fa fa-close"></i>
          Cancel
         </button>
        </div>
       </div>
      </div>
     </div>
    </div>
   </div>
  </div>
 </div>
</div>